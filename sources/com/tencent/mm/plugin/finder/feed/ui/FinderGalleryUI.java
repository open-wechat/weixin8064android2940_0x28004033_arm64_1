package com.tencent.mm.plugin.finder.feed.ui;

import android.content.Intent;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.FinderPickerDataReportStruct;
import com.tencent.mm.plugin.finder.storage.ad0;
import com.tencent.mm.plugin.finder.ui.MMFinderUI;
import kotlin.Metadata;
import org.json.JSONException;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/finder/feed/ui/FinderGalleryUI;", "Lcom/tencent/mm/plugin/finder/ui/MMFinderUI;", "<init>", "()V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderGalleryUI extends MMFinderUI {

    /* renamed from: r, reason: collision with root package name */
    public com.tencent.mm.plugin.finder.gallery.i f103458r;

    /* renamed from: s, reason: collision with root package name */
    public com.tencent.mm.plugin.finder.gallery.d f103459s;

    /* renamed from: q, reason: collision with root package name */
    public final String f103457q = "Finder.FinderGalleryUI";

    /* renamed from: t, reason: collision with root package name */
    public final oh5.g f103460t = oh5.h.a(new q4(this));

    /* renamed from: u, reason: collision with root package name */
    public final oh5.g f103461u = oh5.h.a(new p4(this));

    public final com.tencent.mm.plugin.finder.gallery.d T6() {
        com.tencent.mm.plugin.finder.gallery.d dVar = this.f103459s;
        if (dVar != null) {
            return dVar;
        }
        kotlin.jvm.internal.o.o("galleryConfig");
        throw null;
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.aji;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        T6().h(this, i16, i17, intent, com.tencent.mm.plugin.finder.gallery.c.f105521d);
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (this.f103459s != null) {
            T6().j();
        }
        super.onBackPressed();
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x01b1  */
    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onCreate(android.os.Bundle r14) {
        /*
            Method dump skipped, instructions count: 522
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.feed.ui.FinderGalleryUI.onCreate(android.os.Bundle):void");
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() throws JSONException {
        com.tencent.mm.plugin.finder.gallery.i0 i0Var;
        com.tencent.mm.plugin.finder.gallery.i iVar = this.f103458r;
        if (iVar == null) {
            kotlin.jvm.internal.o.o("galleryCore");
            throw null;
        }
        if (iVar.f105545i >= 0) {
            ((rj2.p) ((w00.e) bv4.n0.c(w00.e.class))).getClass();
            im2.e0.f270956a.r(iVar.f105547k);
        }
        com.tencent.mm.plugin.finder.gallery.b0 b0Var = com.tencent.mm.plugin.finder.gallery.b0.f105516a;
        com.tencent.mm.plugin.finder.gallery.j0 j0Var = (com.tencent.mm.plugin.finder.gallery.j0) ph5.n0.Y(iVar.f105542f, iVar.f105543g.getCurrentItem());
        int i16 = (j0Var == null || (i0Var = j0Var.f105552d) == null) ? 0 : i0Var.f105549a;
        FinderPickerDataReportStruct finderPickerDataReportStruct = new FinderPickerDataReportStruct();
        finderPickerDataReportStruct.q(com.tencent.mm.plugin.finder.gallery.b0.f105517b);
        finderPickerDataReportStruct.f54650e = com.tencent.mm.plugin.finder.gallery.b0.f105518c;
        finderPickerDataReportStruct.f54651f = 3L;
        finderPickerDataReportStruct.p(b0Var.a(i16));
        finderPickerDataReportStruct.f54653h = b0Var.b(i16);
        finderPickerDataReportStruct.s("");
        finderPickerDataReportStruct.r(String.valueOf(nt0.kc.c()));
        finderPickerDataReportStruct.k();
        b0Var.h(finderPickerDataReportStruct);
        super.onDestroy();
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        if (((ad0) ((pp2.ia) bv4.n0.c(pp2.ia.class))).isTeenMode()) {
            return;
        }
        removeOptionMenu(3);
    }
}
