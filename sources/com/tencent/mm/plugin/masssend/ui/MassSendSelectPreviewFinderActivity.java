package com.tencent.mm.plugin.masssend.ui;

import android.os.Bundle;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import b32.g1;
import b32.s1;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.assist.r7;
import com.tencent.mm.plugin.finder.service.t1;
import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.plugin.secdata.ui.MMSecDataActivity;
import com.tencent.mm.protocal.protobuf.FinderAuthInfo;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.ui.MMFragmentActivity;
import dz0.w6;
import e64.j0;
import e64.t;
import h64.z0;
import j43.j2;
import j43.k2;
import j43.l2;
import j43.m2;
import j43.n2;
import j43.o2;
import j43.p2;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import nt0.kc;
import oe2.o1;
import oe2.p1;
import oe2.w;
import oh5.g;
import oh5.h;
import p55.d;
import pp2.f5;
import pp2.i5;
import pp2.la;
import qo4.l1;
import s35.n;
import s44.r0;
import tw4.a;
import y45.r;

@a(32)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/masssend/ui/MassSendSelectPreviewFinderActivity;", "Lcom/tencent/mm/plugin/secdata/ui/MMSecDataActivity;", "<init>", "()V", "app_release"}, k = 1, mv = {1, 9, 0})
@d(0)
/* loaded from: classes9.dex */
public final class MassSendSelectPreviewFinderActivity extends MMSecDataActivity {

    /* renamed from: e, reason: collision with root package name */
    public final g f139779e = h.a(new m2(this));

    /* renamed from: f, reason: collision with root package name */
    public final g f139780f = h.a(new l2(this));

    /* renamed from: g, reason: collision with root package name */
    public final g f139781g = h.a(new p2(this));

    /* renamed from: h, reason: collision with root package name */
    public final g f139782h = h.a(new j2(this));

    /* renamed from: i, reason: collision with root package name */
    public final g f139783i = h.a(new k2(this));

    /* renamed from: m, reason: collision with root package name */
    public r f139784m;

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.dnd;
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        r rVar;
        l1.f(this);
        super.onCreate(bundle);
        setActionbarColor(0);
        getWindow().getDecorView().setSystemUiVisibility(1792);
        n.e(getWindow());
        setNavigationbarColor(getResources().getColor(R.color.a9e));
        setMMTitle("");
        hideActionbarLine();
        setBackBtn(new n2(this));
        byte[] byteArrayExtra = getIntent().getByteArrayExtra("SELECT_OBJECT");
        r rVarTd = null;
        if (byteArrayExtra == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MassSendSelectPreviewFinderActivity", "finderObj bytes == null", null);
            finish();
            return;
        }
        FinderObject finderObject = new FinderObject();
        finderObject.parseFrom(byteArrayExtra);
        i5 i5Var = (i5) n0.c(i5.class);
        FinderContact contact = finderObject.getContact();
        ((t1) i5Var).getClass();
        s1 s1VarH = contact != null ? b32.d.h(contact, null, false, 3, null) : null;
        String avatarUrl = s1VarH != null ? s1VarH.getAvatarUrl() : null;
        ((f5) n0.c(f5.class)).getClass();
        Object value = ((oh5.n) this.f139780f).getValue();
        o.f(value, "getValue(...)");
        ImageView imageView = (ImageView) value;
        if (avatarUrl == null) {
            avatarUrl = "";
        }
        f40 f40Var = f40.W;
        p1 p1Var = p1.f319052a;
        p1Var.a().c(new w(avatarUrl, f40Var), imageView, p1Var.h(o1.f319029h));
        Object value2 = ((oh5.n) this.f139781g).getValue();
        o.f(value2, "getValue(...)");
        ((TextView) value2).setText(s1VarH != null ? s1VarH.G0() : "");
        FinderAuthInfo finderAuthInfoDa = ((t1) ((i5) n0.c(i5.class))).da(s1VarH);
        ((f5) n0.c(f5.class)).getClass();
        g1 g1Var = g1.f11555a;
        Object value3 = ((oh5.n) this.f139783i).getValue();
        o.f(value3, "getValue(...)");
        la.a(g1Var, (ImageView) value3, finderAuthInfoDa, 0, 4, null);
        Object value4 = ((oh5.n) this.f139782h).getValue();
        o.f(value4, "getValue(...)");
        ((Button) value4).setOnClickListener(new o2(this));
        ((w6) ((f5) n0.c(f5.class))).getClass();
        j0 j0VarF = r7.f97042a.f(finderObject);
        t tVar = new t();
        tVar.f219338d = 0;
        tVar.f219339e = 4;
        tVar.f219341g = kc.e();
        r0 r0VarA = z0.f259495a.a(j0VarF.f219189d);
        if (r0VarA != null) {
            Object value5 = ((oh5.n) this.f139779e).getValue();
            o.f(value5, "getValue(...)");
            rVarTd = r0VarA.Td("finder@inner", (FrameLayout) value5, j0VarF, tVar);
        }
        this.f139784m = rVarTd;
        AppCompatActivity context = getContext();
        if ((context instanceof MMFragmentActivity) && (rVar = this.f139784m) != null) {
            rVar.U((MMFragmentActivity) context);
        }
        r rVar2 = this.f139784m;
        if (rVar2 == null || rVar2.f429916d) {
            return;
        }
        rVar2.i();
        rVar2.g();
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        r rVar = this.f139784m;
        if (rVar == null || !rVar.f429916d) {
            return;
        }
        rVar.h();
        rVar.f();
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        r rVar = this.f139784m;
        if (rVar == null || rVar.f429916d) {
            return;
        }
        rVar.i();
        rVar.g();
    }
}
