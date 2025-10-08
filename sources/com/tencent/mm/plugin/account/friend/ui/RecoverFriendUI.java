package com.tencent.mm.plugin.account.friend.ui;

import android.database.Cursor;
import android.os.Bundle;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.account.friend.model.RecoverFriendPresenter;
import com.tencent.mm.plugin.account.friend.widget.RecoverFriendSortView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import nz0.i;
import rg0.j1;
import rz0.a2;
import rz0.z1;
import sz0.w0;
import xu4.a0;
import yz0.e;

/* loaded from: classes7.dex */
public class RecoverFriendUI extends MMActivity {

    /* renamed from: e, reason: collision with root package name */
    public final RecoverFriendPresenter f68941e = new RecoverFriendPresenter(this);

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.cdf;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        String stringExtra = getIntent().getStringExtra("key_session_id");
        String stringExtra2 = getIntent().getStringExtra("key_old_username");
        RecoverFriendPresenter recoverFriendPresenter = this.f68941e;
        recoverFriendPresenter.f68879h = stringExtra;
        recoverFriendPresenter.f68878g = stringExtra2;
        setMMTitle(R.string.g0s);
        recoverFriendPresenter.getClass();
        m2.j("MicroMsg.RecoverFriendPresenter", "onUICreate", null);
        recoverFriendPresenter.f68876e = (RecoverFriendSortView) recoverFriendPresenter.f68875d.findViewById(R.id.gev);
        j1.d().a(3513, recoverFriendPresenter);
        Cursor cursorRawQuery = ((i) ((e) n0.c(e.class))).aa().rawQuery("SELECT seq FROM OldAccountFriend WHERE oldUsername = " + a0.q(recoverFriendPresenter.f68878g) + "ORDER BY seq DESC", new String[0]);
        if (cursorRawQuery != null) {
            try {
                i = cursorRawQuery.moveToFirst() ? cursorRawQuery.getInt(0) : 0;
            } finally {
                cursorRawQuery.close();
            }
        }
        recoverFriendPresenter.d(i);
        recoverFriendPresenter.f68876e.getScrollBar().setVisibility(8);
        recoverFriendPresenter.f68876e.getListView().setOnScrollListener(new z1(recoverFriendPresenter));
        RecoverFriendSortView recoverFriendSortView = recoverFriendPresenter.f68876e;
        recoverFriendSortView.f68942s = recoverFriendPresenter.f68878g;
        recoverFriendSortView.setOnItemClickListener(new a2(recoverFriendPresenter));
        recoverFriendPresenter.alive();
        setBackBtn(new w0(this));
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        RecoverFriendPresenter recoverFriendPresenter = this.f68941e;
        recoverFriendPresenter.getClass();
        m2.j("MicroMsg.RecoverFriendPresenter", "onUIDestroy", null);
        j1.d().s(3513, recoverFriendPresenter);
        recoverFriendPresenter.dead();
    }
}
