package com.tencent.mm.plugin.finder.activity.uic;

import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.y2;
import com.tencent.mm.ui.widget.MMEditText;
import wq4.gi2;

/* loaded from: classes7.dex */
public final class l0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c1 f96417d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l0(c1 c1Var) {
        super(1);
        this.f96417d = c1Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        com.tencent.mm.modelbase.f it = (com.tencent.mm.modelbase.f) obj;
        kotlin.jvm.internal.o.g(it, "it");
        c1 c1Var = this.f96417d;
        c1.C3(c1Var);
        long j16 = ((gi2) it.f66523d).getLong(1);
        rg0.j1.u().d().x(y2.USERINFO_FINDER_POST_ACTIVITY_READ_LICENSE_BOOLEAN_SYNC, Boolean.TRUE);
        MMEditText mMEditText = c1Var.f96354e;
        if (mMEditText == null) {
            kotlin.jvm.internal.o.o("nameEdit");
            throw null;
        }
        String string = mMEditText.getText().toString();
        MMEditText mMEditText2 = c1Var.f96355f;
        if (mMEditText2 == null) {
            kotlin.jvm.internal.o.o("descEdit");
            throw null;
        }
        String string2 = mMEditText2.getText().toString();
        Intent intent = new Intent();
        intent.putExtra("key_topic_id", j16);
        intent.putExtra("key_activity_name", string);
        intent.putExtra("key_activity_desc", string2);
        intent.putExtra("key_nick_name", c1Var.A);
        intent.putExtra("key_activity_local_cover_url", c1Var.H);
        intent.putExtra("key_cover_url", c1Var.G);
        intent.putExtra("key_activity_type", 101);
        intent.putExtra("key_activity_end_time", c1Var.f96369w);
        m2.j("FinderActivityPostUI", "eventTopicId:" + j16 + "  name:" + string + "  desc:" + string2, null);
        AppCompatActivity activity = c1Var.getActivity();
        activity.setResult(-1, intent);
        if (!activity.isFinishing()) {
            activity.finish();
        }
        return oh5.f0.f319900a;
    }
}
