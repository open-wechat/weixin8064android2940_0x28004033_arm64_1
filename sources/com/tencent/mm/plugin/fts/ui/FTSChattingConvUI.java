package com.tencent.mm.plugin.fts.ui;

import android.app.ActivityOptions;
import android.content.Intent;
import android.os.Bundle;
import android.util.Pair;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.oj;
import java.util.ArrayList;
import java.util.Collections;

@rg0.a2
/* loaded from: classes9.dex */
public class FTSChattingConvUI extends FTSBaseUI implements View.OnClickListener {

    /* renamed from: p, reason: collision with root package name */
    public String f129639p;

    /* renamed from: r, reason: collision with root package name */
    public View f129641r;

    /* renamed from: t, reason: collision with root package name */
    public com.tencent.mm.storage.e2 f129643t;

    /* renamed from: u, reason: collision with root package name */
    public int f129644u;

    /* renamed from: v, reason: collision with root package name */
    public o1 f129645v;

    /* renamed from: q, reason: collision with root package name */
    public boolean f129640q = false;

    /* renamed from: s, reason: collision with root package name */
    public boolean f129642s = true;

    @Override // com.tencent.mm.plugin.fts.ui.FTSBaseUI
    public c0 L6(t0 t0Var) {
        if (this.f129645v == null) {
            this.f129645v = new o1(t0Var, this.f129639p);
        }
        return this.f129645v;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v4, types: [int] */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference failed for: r11v7 */
    @Override // com.tencent.mm.plugin.fts.ui.FTSBaseUI
    public void M6(String str) {
        super.M6(str);
        if (!x8.K0(str)) {
            this.f129642s = false;
        }
        ?? E4 = com.tencent.mm.storage.d3.E4(this.f129639p);
        if (this.f129640q) {
            E4 = 2;
        }
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(14569, 0, 1, 0, 0, 0, 0, 0, Integer.valueOf(this.f129644u), Integer.valueOf((int) E4));
    }

    @Override // com.tencent.mm.plugin.fts.ui.FTSBaseUI, com.tencent.mm.plugin.fts.ui.t0
    public void O4(View view, js2.g gVar, boolean z16) {
        if (com.tencent.mm.storage.d3.E4(this.f129639p)) {
            X6(this.f129597n, 10, 5, gVar.f283904b + 1);
        } else {
            X6(this.f129597n, 11, 5, gVar.f283904b + 1);
        }
    }

    @Override // com.tencent.mm.plugin.fts.ui.FTSBaseUI
    public void O6() {
        this.f129639p = getIntent().getStringExtra("detail_username");
        ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().m(this.f129639p);
        this.f129640q = getIntent().getBooleanExtra("detail_user_dismiss", false);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTS.FTSChattingConvUI", "initSearchData conversation=%s", this.f129639p);
    }

    @Override // com.tencent.mm.plugin.fts.ui.FTSBaseUI
    public void Q6() {
        super.Q6();
        View view = this.f129641r;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/fts/ui/FTSChattingConvUI", "setEmptyQueryView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/fts/ui/FTSChattingConvUI", "setEmptyQueryView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // com.tencent.mm.plugin.fts.ui.FTSBaseUI
    public void R6() {
        super.R6();
        View view = this.f129641r;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/fts/ui/FTSChattingConvUI", "setExistResultView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/fts/ui/FTSChattingConvUI", "setExistResultView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // com.tencent.mm.plugin.fts.ui.FTSBaseUI
    public void S6() {
        super.S6();
        View view = this.f129641r;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/fts/ui/FTSChattingConvUI", "setNoResultView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/fts/ui/FTSChattingConvUI", "setNoResultView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // com.tencent.mm.plugin.fts.ui.FTSBaseUI
    public void T6() {
        super.T6();
        View view = this.f129641r;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/fts/ui/FTSChattingConvUI", "setSearchLoadingView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/fts/ui/FTSChattingConvUI", "setSearchLoadingView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public final void W6(int i16) {
        if (!com.tencent.mm.storage.d3.E4(this.f129639p)) {
            if (i16 == 0) {
                com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
                Object[] objArr = new Object[9];
                objArr[0] = 0;
                objArr[1] = 0;
                objArr[2] = 1;
                objArr[3] = 0;
                objArr[4] = 0;
                objArr[5] = 0;
                objArr[6] = 0;
                objArr[7] = 0;
                objArr[8] = Integer.valueOf(this.f129640q ? 2 : 0);
                g0Var.c(14569, objArr);
                return;
            }
            com.tencent.mm.plugin.report.service.g0 g0Var2 = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            Object[] objArr2 = new Object[9];
            objArr2[0] = 0;
            objArr2[1] = 0;
            objArr2[2] = 0;
            objArr2[3] = 1;
            objArr2[4] = 0;
            objArr2[5] = 0;
            objArr2[6] = 0;
            objArr2[7] = 0;
            objArr2[8] = Integer.valueOf(this.f129640q ? 2 : 0);
            g0Var2.c(14569, objArr2);
            return;
        }
        com.tencent.mm.storage.e2 e2VarG1 = ((zn1.a) ((ao1.f) rg0.j1.s(ao1.f.class))).a().g1(this.f129639p);
        if (e2VarG1.J0() != null) {
            if (i16 == 0) {
                com.tencent.mm.plugin.report.service.g0 g0Var3 = com.tencent.mm.plugin.report.service.g0.INSTANCE;
                Object[] objArr3 = new Object[9];
                objArr3[0] = 0;
                objArr3[1] = 0;
                objArr3[2] = 1;
                objArr3[3] = 0;
                objArr3[4] = 0;
                objArr3[5] = 0;
                objArr3[6] = 0;
                objArr3[7] = Integer.valueOf(e2VarG1.J0().size());
                objArr3[8] = Integer.valueOf(this.f129640q ? 2 : 1);
                g0Var3.c(14569, objArr3);
                return;
            }
            com.tencent.mm.plugin.report.service.g0 g0Var4 = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            Object[] objArr4 = new Object[9];
            objArr4[0] = 0;
            objArr4[1] = 0;
            objArr4[2] = 0;
            objArr4[3] = 1;
            objArr4[4] = 0;
            objArr4[5] = 0;
            objArr4[6] = 0;
            objArr4[7] = Integer.valueOf(e2VarG1.J0().size());
            objArr4[8] = Integer.valueOf(this.f129640q ? 2 : 1);
            g0Var4.c(14569, objArr4);
        }
    }

    public final void X6(String str, int i16, int i17, int i18) {
        com.tencent.mm.plugin.report.service.g0.INSTANCE.kvStat(13234, String.format("%s,%d,%d,%d,%d", str, Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18), 0));
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.bbx;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        super.initView();
        if (com.tencent.mm.storage.d3.E4(this.f129639p)) {
            com.tencent.mm.storage.e2 e2VarG1 = ((zn1.a) ((ao1.f) rg0.j1.s(ao1.f.class))).a().g1(this.f129639p);
            this.f129643t = e2VarG1;
            if (e2VarG1.J0() != null) {
                this.f129644u = this.f129643t.J0().size();
            }
        }
        View viewFindViewById = findViewById(R.id.mfb);
        this.f129641r = viewFindViewById;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/fts/ui/FTSChattingConvUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/fts/ui/FTSChattingConvUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.gs6);
        recyclerView.setLayoutManager(new GridLayoutManager(getContext(), 3));
        recyclerView.N(new p1(this));
        recyclerView.setAdapter(new r1(this));
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Bundle bundle;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/fts/ui/FTSChattingConvUI", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        if (!(view instanceof TextView)) {
            ie0.a.h(this, "com/tencent/mm/plugin/fts/ui/FTSChattingConvUI", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        this.f129642s = false;
        int iIntValue = ((Integer) view.getTag()).intValue();
        if (!com.tencent.mm.storage.d3.E4(this.f129639p)) {
            iIntValue++;
        }
        if (iIntValue == 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTS.FTSChattingConvUI", "onSearchMemberDetail", null);
            Intent intent = new Intent();
            intent.putExtra("from_scene", 1);
            intent.putExtra("RoomInfo_Id", this.f129639p);
            intent.putExtra(FFmpegMetadataRetriever.METADATA_KEY_TITLE, getResources().getString(R.string.ic8));
            oq4.l.u(this, "com.tencent.mm.chatroom.ui.SeeMemberRecordUI", intent, null);
        } else if (iIntValue == 1) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTS.FTSChattingConvUI", "onSearchDateDetail", null);
            Intent intent2 = new Intent();
            intent2.putExtra("detail_username", this.f129639p);
            oq4.l.u(this, "com.tencent.mm.chatroom.ui.SelectDateUI", intent2, null);
            W6(0);
        } else if (iIntValue == 2) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTS.FTSChattingConvUI", "onSeeImageVideoHistory", null);
            Intent intent3 = new Intent();
            intent3.putExtra("kintent_talker", this.f129639p);
            intent3.putExtra("key_media_type", 1);
            intent3.putExtra("key_gallery_enter_scene", 2);
            intent3.addFlags(67108864);
            oq4.l.u(this, "com.tencent.mm.ui.chatting.gallery.MediaHistoryGalleryUI", intent3, null);
            W6(1);
        } else if (iIntValue == 3) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTS.FTSChattingConvUI", "onSeeFileHistory", null);
            Intent intent4 = new Intent();
            intent4.putExtra("kintent_talker", this.f129639p);
            intent4.putExtra("key_media_type", 2);
            bundle = oj.C() ? null : ActivityOptions.makeSceneTransitionAnimation(this, new Pair[0]).toBundle();
            intent4.putExtra("detail_user_dismiss", this.f129640q);
            oq4.l.u(this, "com.tencent.mm.ui.chatting.gallery.MediaHistoryListUI", intent4, bundle);
        } else if (iIntValue == 4) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTS.FTSChattingConvUI", "onSeeUrlHistory", null);
            Intent intent5 = new Intent();
            intent5.putExtra("kintent_talker", this.f129639p);
            intent5.putExtra("key_media_type", 3);
            bundle = oj.C() ? null : ActivityOptions.makeSceneTransitionAnimation(this, new Pair[0]).toBundle();
            intent5.putExtra("detail_user_dismiss", this.f129640q);
            oq4.l.u(this, "com.tencent.mm.ui.chatting.gallery.MediaHistoryListUI", intent5, bundle);
        } else if (iIntValue == 5) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTS.FTSChattingConvUI", "onSeeUrlHistory", null);
            Intent intent6 = new Intent();
            intent6.putExtra("kintent_talker", this.f129639p);
            intent6.putExtra("key_media_type", 4);
            bundle = oj.C() ? null : ActivityOptions.makeSceneTransitionAnimation(this, new Pair[0]).toBundle();
            intent6.putExtra("detail_user_dismiss", this.f129640q);
            oq4.l.u(this, "com.tencent.mm.ui.chatting.gallery.MediaHistoryListUI", intent6, bundle);
        } else if (iIntValue == 6) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTS.FTSChattingConvUI", "onSeePayHistory", null);
            Intent intent7 = new Intent();
            intent7.putExtra("kintent_talker", this.f129639p);
            intent7.putExtra("key_media_type", 5);
            bundle = oj.C() ? null : ActivityOptions.makeSceneTransitionAnimation(this, new Pair[0]).toBundle();
            intent7.putExtra("detail_user_dismiss", this.f129640q);
            oq4.l.u(this, "com.tencent.mm.ui.chatting.gallery.MediaHistoryListUI", intent7, bundle);
        } else if (iIntValue == 7) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTS.FTSChattingConvUI", "onSeeAppBrandHistory", null);
            Intent intent8 = new Intent();
            intent8.putExtra("kintent_talker", this.f129639p);
            intent8.putExtra("key_media_type", 6);
            bundle = oj.C() ? null : ActivityOptions.makeSceneTransitionAnimation(this, new Pair[0]).toBundle();
            intent8.putExtra("detail_user_dismiss", this.f129640q);
            oq4.l.u(this, "com.tencent.mm.ui.chatting.gallery.MediaHistoryListUI", intent8, bundle);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/fts/ui/FTSChattingConvUI", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }

    @Override // com.tencent.mm.plugin.fts.ui.FTSBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initView();
        is2.g gVarIa = ((com.tencent.mm.plugin.fts.d0) ((es2.z) bv4.n0.c(es2.z.class))).Ia();
        if (gVarIa != null) {
            ((com.tencent.mm.plugin.fts.n) gVarIa).f129535c = true;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0051  */
    @Override // com.tencent.mm.plugin.fts.ui.FTSBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onDestroy() {
        /*
            r15 = this;
            super.onDestroy()
            com.tencent.mm.plugin.fts.ui.o1 r0 = r15.f129645v
            r0.g()
            java.lang.Class<es2.z> r0 = es2.z.class
            bv4.m r0 = bv4.n0.c(r0)
            es2.z r0 = (es2.z) r0
            com.tencent.mm.plugin.fts.d0 r0 = (com.tencent.mm.plugin.fts.d0) r0
            is2.g r0 = r0.Ia()
            if (r0 == 0) goto L1d
            com.tencent.mm.plugin.fts.n r0 = (com.tencent.mm.plugin.fts.n) r0
            r0.g()
        L1d:
            boolean r0 = r15.f129642s
            if (r0 == 0) goto L8d
            boolean r0 = r15.f129640q
            if (r0 == 0) goto L8d
            java.lang.String r0 = r15.f129639p
            boolean r0 = com.tencent.mm.storage.d3.E4(r0)
            r1 = 0
            if (r0 == 0) goto L51
            java.lang.Class<ao1.f> r0 = ao1.f.class
            wg0.a r0 = rg0.j1.s(r0)
            ao1.f r0 = (ao1.f) r0
            zn1.a r0 = (zn1.a) r0
            com.tencent.mm.storage.f2 r0 = r0.a()
            java.lang.String r2 = r15.f129639p
            com.tencent.mm.storage.e2 r0 = r0.g1(r2)
            java.util.List r2 = r0.J0()
            if (r2 == 0) goto L51
            java.util.List r0 = r0.J0()
            int r0 = r0.size()
            goto L52
        L51:
            r0 = r1
        L52:
            com.tencent.mm.plugin.report.service.g0 r2 = com.tencent.mm.plugin.report.service.g0.INSTANCE
            r3 = 1
            java.lang.Integer r4 = java.lang.Integer.valueOf(r3)
            java.lang.Integer r5 = java.lang.Integer.valueOf(r1)
            java.lang.Integer r6 = java.lang.Integer.valueOf(r1)
            java.lang.Integer r7 = java.lang.Integer.valueOf(r1)
            java.lang.Integer r8 = java.lang.Integer.valueOf(r1)
            java.lang.Integer r9 = java.lang.Integer.valueOf(r1)
            java.lang.Integer r10 = java.lang.Integer.valueOf(r1)
            java.lang.Integer r11 = java.lang.Integer.valueOf(r0)
            r0 = 2
            java.lang.Integer r12 = java.lang.Integer.valueOf(r0)
            java.lang.Integer r13 = java.lang.Integer.valueOf(r1)
            r0 = 99
            java.lang.Integer r14 = java.lang.Integer.valueOf(r0)
            java.lang.Object[] r0 = new java.lang.Object[]{r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14}
            r1 = 14569(0x38e9, float:2.0416E-41)
            r2.c(r1, r0)
        L8d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.fts.ui.FTSChattingConvUI.onDestroy():void");
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        this.f129641r.postDelayed(new q1(this), 128L);
    }
}
