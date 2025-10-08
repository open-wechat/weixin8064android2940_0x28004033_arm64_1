package com.tencent.mm.plugin.sns.ui;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.ting.widget.TingCategoryView;
import com.tencent.mm.pointers.PInt;
import com.tencent.mm.ui.MMActivity;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import wq4.a96;
import wq4.i24;
import wq4.ly5;

/* loaded from: classes4.dex */
public final class b6 extends n1 {

    /* renamed from: g, reason: collision with root package name */
    public tv0.v f158130g;

    /* renamed from: h, reason: collision with root package name */
    public gf5.jx f158131h;

    /* renamed from: i, reason: collision with root package name */
    public String f158132i;

    /* renamed from: j, reason: collision with root package name */
    public String f158133j;

    /* renamed from: k, reason: collision with root package name */
    public String f158134k;

    /* renamed from: l, reason: collision with root package name */
    public byte[] f158135l;

    /* renamed from: m, reason: collision with root package name */
    public tv0.w f158136m;

    /* renamed from: n, reason: collision with root package name */
    public int f158137n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b6(MMActivity context) {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
        this.f158133j = "";
        this.f158134k = "";
    }

    public static final void o(b6 b6Var, String str) {
        SnsMethodCalculate.markStartTimeMs("access$updateThumbData", "com.tencent.mm.plugin.sns.ui.MusicTingCategoryWidget");
        b6Var.getClass();
        SnsMethodCalculate.markStartTimeMs("updateThumbData", "com.tencent.mm.plugin.sns.ui.MusicTingCategoryWidget");
        if (!(str == null || str.length() == 0) && com.tencent.mm.vfs.w6.k(str)) {
            b6Var.f158135l = com.tencent.mm.vfs.w6.O(str, 0, -1);
        }
        SnsMethodCalculate.markEndTimeMs("updateThumbData", "com.tencent.mm.plugin.sns.ui.MusicTingCategoryWidget");
        SnsMethodCalculate.markEndTimeMs("access$updateThumbData", "com.tencent.mm.plugin.sns.ui.MusicTingCategoryWidget");
    }

    @Override // com.tencent.mm.plugin.sns.ui.z4
    public View b() {
        SnsMethodCalculate.markStartTimeMs("initView", "com.tencent.mm.plugin.sns.ui.MusicTingCategoryWidget");
        View viewInflate = com.tencent.mm.ui.ad.b(this.f159994d).inflate(R.layout.d2z, (ViewGroup) null);
        TingCategoryView tingCategoryView = (TingCategoryView) viewInflate.findViewById(R.id.o9e);
        if (tingCategoryView != null) {
            tingCategoryView.setContainerBackgroundColor(tingCategoryView.getContext().getResources().getColor(R.color.f35333d));
            Context context = tingCategoryView.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            tingCategoryView.g(x74.d.c(context, this.f158131h, null));
        }
        SnsMethodCalculate.markEndTimeMs("initView", "com.tencent.mm.plugin.sns.ui.MusicTingCategoryWidget");
        return viewInflate;
    }

    @Override // com.tencent.mm.plugin.sns.ui.z4
    public boolean c(int i16, int i17, nn5.i iVar, String str, List list, i24 i24Var, LinkedList linkedList, int i18, boolean z16, List list2, PInt pInt, String str2, int i19, int i26) throws NoSuchAlgorithmException {
        String str3;
        String str4;
        SnsMethodCalculate.markStartTimeMs("commit", "com.tencent.mm.plugin.sns.ui.MusicTingCategoryWidget");
        if (this.f158135l != null) {
            p(str, linkedList, iVar, i24Var, z16, list2, i16, i19, i26, pInt, i18, list);
            str4 = "com.tencent.mm.plugin.sns.ui.MusicTingCategoryWidget";
            str3 = "commit";
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MusicTingCategoryWidget", "commit thumbData null and try to download, coverUrl: %s", this.f158132i);
            qa0.t tVar = (qa0.t) bv4.n0.c(qa0.t.class);
            String str5 = this.f158132i;
            if (str5 == null) {
                str5 = "";
            }
            str3 = "commit";
            str4 = "com.tencent.mm.plugin.sns.ui.MusicTingCategoryWidget";
            ((s74.m0) tVar).fa(str5, new z5(this, str, linkedList, iVar, i24Var, z16, list2, i16, i19, i26, pInt, i18, list));
        }
        com.tencent.mm.plugin.sns.model.l4.Vc().d();
        this.f159994d.finish();
        SnsMethodCalculate.markEndTimeMs(str3, str4);
        return false;
    }

    @Override // com.tencent.mm.plugin.sns.ui.n1, com.tencent.mm.plugin.sns.ui.z4
    public boolean e() {
        SnsMethodCalculate.markStartTimeMs("handleronDestroy", "com.tencent.mm.plugin.sns.ui.MusicTingCategoryWidget");
        super.e();
        SnsMethodCalculate.markEndTimeMs("handleronDestroy", "com.tencent.mm.plugin.sns.ui.MusicTingCategoryWidget");
        return false;
    }

    @Override // com.tencent.mm.plugin.sns.ui.z4
    public boolean f() {
        SnsMethodCalculate.markStartTimeMs("enableNext", "com.tencent.mm.plugin.sns.ui.MusicTingCategoryWidget");
        SnsMethodCalculate.markEndTimeMs("enableNext", "com.tencent.mm.plugin.sns.ui.MusicTingCategoryWidget");
        return true;
    }

    @Override // com.tencent.mm.plugin.sns.ui.z4
    public void g(Bundle bundle) {
        SnsMethodCalculate.markStartTimeMs("hanlerOnSave", "com.tencent.mm.plugin.sns.ui.MusicTingCategoryWidget");
        SnsMethodCalculate.markEndTimeMs("hanlerOnSave", "com.tencent.mm.plugin.sns.ui.MusicTingCategoryWidget");
    }

    @Override // com.tencent.mm.plugin.sns.ui.z4
    public boolean h() {
        SnsMethodCalculate.markStartTimeMs("beforeCommit", "com.tencent.mm.plugin.sns.ui.MusicTingCategoryWidget");
        SnsMethodCalculate.markEndTimeMs("beforeCommit", "com.tencent.mm.plugin.sns.ui.MusicTingCategoryWidget");
        return true;
    }

    @Override // com.tencent.mm.plugin.sns.ui.n1, com.tencent.mm.plugin.sns.ui.z4
    public void i(Bundle bundle) throws NoSuchAlgorithmException {
        Map mapC;
        SnsMethodCalculate.markStartTimeMs("handlerOnCreate", "com.tencent.mm.plugin.sns.ui.MusicTingCategoryWidget");
        super.i(bundle);
        MMActivity mMActivity = this.f159994d;
        String stringExtra = mMActivity.getIntent().getStringExtra("Ksnsupload_ting_album_share_object_xml");
        boolean z16 = true;
        if (!(stringExtra == null || stringExtra.length() == 0) && (mapC = com.tencent.mm.sdk.platformtools.da.c(stringExtra, "tingCategoryItem", null)) != null) {
            tv0.v vVar = new tv0.v();
            a96 a96VarIa = ((pa0.m4) ((vj.k9) bv4.n0.c(vj.k9.class))).Ia("", mapC);
            vVar.f367136a = a96VarIa;
            this.f158130g = vVar;
            gf5.jx jxVarU = x74.d.u(a96VarIa.f394558e);
            this.f158131h = jxVarU;
            this.f158132i = x74.d.k(jxVarU);
            StringBuilder sb6 = new StringBuilder("shareTingCategory tingAlbumXml: ");
            sb6.append(stringExtra);
            sb6.append(", tingCategoryItem.type: ");
            gf5.jx jxVar = this.f158131h;
            sb6.append(jxVar != null ? Integer.valueOf(jxVar.f241433n) : null);
            sb6.append(", tingCategoryItem.category_id: ");
            gf5.jx jxVar2 = this.f158131h;
            sb6.append(jxVar2 != null ? jxVar2.c() : null);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MusicTingCategoryWidget", sb6.toString(), null);
        }
        this.f158136m = tv0.w.f(mMActivity.getIntent());
        this.f158137n = mMActivity.getIntent().getIntExtra("Ksnsupload_source", 0);
        String stringExtra2 = mMActivity.getIntent().getStringExtra("Ksnsupload_title");
        if (stringExtra2 == null) {
            stringExtra2 = "";
        }
        this.f158134k = stringExtra2;
        String stringExtra3 = mMActivity.getIntent().getStringExtra("Ksnsupload_link");
        this.f158133j = stringExtra3 != null ? stringExtra3 : "";
        SnsMethodCalculate.markStartTimeMs("initThumbData", "com.tencent.mm.plugin.sns.ui.MusicTingCategoryWidget");
        String str = this.f158132i;
        if (str != null && str.length() != 0) {
            z16 = false;
        }
        if (!z16) {
            ((s74.m0) ((qa0.t) bv4.n0.c(qa0.t.class))).fa(this.f158132i, new a6(this));
        }
        SnsMethodCalculate.markEndTimeMs("initThumbData", "com.tencent.mm.plugin.sns.ui.MusicTingCategoryWidget");
        SnsMethodCalculate.markEndTimeMs("handlerOnCreate", "com.tencent.mm.plugin.sns.ui.MusicTingCategoryWidget");
    }

    @Override // com.tencent.mm.plugin.sns.ui.z4
    public boolean j() {
        SnsMethodCalculate.markStartTimeMs("needAutoDraft", "com.tencent.mm.plugin.sns.ui.MusicTingCategoryWidget");
        SnsMethodCalculate.markEndTimeMs("needAutoDraft", "com.tencent.mm.plugin.sns.ui.MusicTingCategoryWidget");
        return true;
    }

    @Override // com.tencent.mm.plugin.sns.ui.z4
    public boolean onActivityResult(int i16, int i17, Intent intent) {
        SnsMethodCalculate.markStartTimeMs("onActivityResult", "com.tencent.mm.plugin.sns.ui.MusicTingCategoryWidget");
        SnsMethodCalculate.markEndTimeMs("onActivityResult", "com.tencent.mm.plugin.sns.ui.MusicTingCategoryWidget");
        return false;
    }

    public final void p(String str, LinkedList linkedList, nn5.i iVar, i24 i24Var, boolean z16, List list, int i16, int i17, int i18, PInt pInt, int i19, List list2) {
        SnsMethodCalculate.markStartTimeMs("doCommit", "com.tencent.mm.plugin.sns.ui.MusicTingCategoryWidget");
        com.tencent.mm.plugin.sns.model.h8 h8Var = new com.tencent.mm.plugin.sns.model.h8(48, this.f159994d);
        tv0.v vVar = this.f158130g;
        if (vVar != null) {
            SnsMethodCalculate.markStartTimeMs("setShareTingAlbum", "com.tencent.mm.plugin.sns.model.UploadPackHelper");
            h8Var.f154464f.ContentObj.A = vVar.f367136a;
            SnsMethodCalculate.markEndTimeMs("setShareTingAlbum", "com.tencent.mm.plugin.sns.model.UploadPackHelper");
        }
        h8Var.C(this.f158134k);
        h8Var.B(this.f158133j);
        h8Var.D(this.f158133j);
        h8Var.s(str);
        byte[] bArr = this.f158135l;
        if (bArr != null) {
            h8Var.c(bArr, "", "");
        }
        h8Var.N(this.f158137n);
        h8Var.w(linkedList);
        if (iVar != null) {
            h8Var.U(iVar.f312929d, iVar.f312930e);
        }
        h8Var.A(i24Var);
        h8Var.y(z16 ? 1 : 0);
        h8Var.x(list);
        h8Var.G(i16);
        h8Var.O(null, null, null, i17, i18);
        if (pInt != null) {
            pInt.value = h8Var.k();
        }
        if (i19 > dw3.a.f216871a) {
            h8Var.t(1, 4);
        }
        if (list2 != null) {
            LinkedList linkedList2 = new LinkedList();
            ((m70.e) ((n70.z) bv4.n0.c(n70.z.class))).getClass();
            List listB = qp4.c.b();
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                String str2 = (String) it.next();
                if (!((ArrayList) listB).contains(str2)) {
                    ly5 ly5Var = new ly5();
                    ly5Var.f404517d = str2;
                    linkedList2.add(ly5Var);
                }
            }
            h8Var.X(linkedList2);
        }
        m(h8Var);
        int i26 = h8Var.i();
        tv0.w wVar = this.f158136m;
        if (wVar != null) {
            wVar.a(i26);
            com.tencent.mm.plugin.sns.statistics.q0.f155239b.c(wVar);
        }
        SnsMethodCalculate.markEndTimeMs("doCommit", "com.tencent.mm.plugin.sns.ui.MusicTingCategoryWidget");
    }
}
