package com.tencent.mm.plugin.finder.ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.presenter.contract.FinderBlockListContract;
import com.tencent.mm.plugin.finder.storage.b50;
import com.tencent.mm.plugin.finder.storage.g50;
import com.tencent.mm.plugin.finder.storage.id0;
import com.tencent.mm.protocal.protobuf.FinderContact;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import org.json.JSONException;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/finder/ui/FinderBlockListUI;", "Lcom/tencent/mm/plugin/finder/ui/MMFinderUI;", "<init>", "()V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class FinderBlockListUI extends MMFinderUI {

    /* renamed from: t, reason: collision with root package name */
    public static final /* synthetic */ int f120834t = 0;

    /* renamed from: q, reason: collision with root package name */
    public final String f120835q = "Finder.FinderBlockListUI";

    /* renamed from: r, reason: collision with root package name */
    public FinderBlockListContract.BlockListPresenter f120836r;

    /* renamed from: s, reason: collision with root package name */
    public id0 f120837s;

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.aed;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        int intExtra = getIntent().getIntExtra("BLOCK_LIST_TYPE", 0);
        id0 rVar = intExtra != 1 ? intExtra != 2 ? intExtra != 3 ? null : new com.tencent.mm.plugin.finder.storage.r() : new g50() : new b50();
        this.f120837s = rVar;
        if (rVar == null) {
            finish();
        }
        id0 id0Var = this.f120837s;
        kotlin.jvm.internal.o.d(id0Var);
        setMMTitle(id0Var.i());
        setBackBtn(new u1(this));
        id0 id0Var2 = this.f120837s;
        kotlin.jvm.internal.o.d(id0Var2);
        this.f120836r = new FinderBlockListContract.BlockListPresenter(id0Var2);
        View contentView = getContentView();
        kotlin.jvm.internal.o.f(contentView, "getContentView(...)");
        FinderBlockListContract.BlockListPresenter blockListPresenter = this.f120836r;
        kotlin.jvm.internal.o.d(blockListPresenter);
        FinderBlockListContract.BlockListViewCallback blockListViewCallback = new FinderBlockListContract.BlockListViewCallback(this, contentView, blockListPresenter);
        FinderBlockListContract.BlockListPresenter blockListPresenter2 = this.f120836r;
        kotlin.jvm.internal.o.d(blockListPresenter2);
        blockListPresenter2.f115652e = blockListViewCallback;
        blockListViewCallback.b();
        id0 id0Var3 = this.f120837s;
        kotlin.jvm.internal.o.d(id0Var3);
        if (id0Var3.a()) {
            addIconOptionMenu(0, getString(R.string.eol), R.raw.icons_outlined_add_friends, new v1(this));
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        if (i16 == 1) {
            List<String> listO1 = com.tencent.mm.sdk.platformtools.x8.O1(intent != null ? intent.getStringExtra("Select_Contact") : null, ",");
            kotlin.jvm.internal.o.d(listO1);
            ArrayList arrayList = new ArrayList(ph5.d0.q(listO1, 10));
            for (String str : listO1) {
                FinderContact finderContact = new FinderContact();
                finderContact.setUsername(str);
                arrayList.add(finderContact);
            }
            FinderBlockListContract.BlockListPresenter blockListPresenter = this.f120836r;
            if (blockListPresenter != null) {
                ArrayList arrayList2 = new ArrayList(ph5.d0.q(arrayList, 10));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    String username = ((FinderContact) it.next()).getUsername();
                    if (username == null) {
                        username = "";
                    }
                    arrayList2.add(username);
                }
                blockListPresenter.f115651d.b(arrayList2);
            }
        }
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initView();
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() throws JSONException {
        super.onDestroy();
        FinderBlockListContract.BlockListPresenter blockListPresenter = this.f120836r;
        if (blockListPresenter != null) {
            blockListPresenter.onDetach();
        }
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        FinderBlockListContract.BlockListPresenter blockListPresenter = this.f120836r;
        if (blockListPresenter != null) {
            blockListPresenter.e();
        }
    }
}
