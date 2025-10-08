package rt2;

import android.app.Activity;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.autogen.mmdata.rpt.GalleryTecReportStruct;
import com.tencent.mm.plugin.gallery.ui.ImageFolderMgrView;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;

/* loaded from: classes10.dex */
public final class l implements gt2.o {

    /* renamed from: a */
    public final /* synthetic */ o f349477a;

    /* renamed from: b */
    public final /* synthetic */ AppCompatActivity f349478b;

    public l(o oVar, AppCompatActivity appCompatActivity) {
        this.f349477a = oVar;
        this.f349478b = appCompatActivity;
    }

    @Override // gt2.o
    public void a() {
        AppCompatActivity activity = this.f349478b;
        kotlin.jvm.internal.o.g(activity, "activity");
        h0 h0Var = (h0) d05.z.f207384a.a(activity).a(h0.class);
        h0Var.getClass();
        m2.j(h0Var.f349442f, "disableShow force=false", null);
        h0Var.f349458y = false;
    }

    @Override // gt2.o
    public void b(List result, boolean z16) {
        String str;
        ImageFolderMgrView imageFolderMgrView;
        kotlin.jvm.internal.o.g(result, "result");
        int size = result.isEmpty() ^ true ? ((ht2.b) result.get(0)).f264804b.size() : 0;
        o oVar = this.f349477a;
        Activity context = oVar.getContext();
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        p0 p0Var = (p0) zVar.a((AppCompatActivity) context).a(p0.class);
        String ticket = oVar.f349501o;
        p0Var.getClass();
        kotlin.jvm.internal.o.g(ticket, "ticket");
        j jVar = (j) ((LinkedHashMap) p0Var.f349514i).get(ticket);
        if (jVar != null) {
            jVar.f349471d = System.currentTimeMillis();
            jVar.f349472e = size;
        }
        if (z16) {
            GalleryTecReportStruct galleryTecReportStruct = p0Var.f349512g;
            if (galleryTecReportStruct.f55472s <= 0) {
                galleryTecReportStruct.f55472s = System.currentTimeMillis();
            }
        }
        List list = oVar.f349500n;
        ((ArrayList) list).clear();
        ((ArrayList) list).addAll(result);
        if (!((ArrayList) list).isEmpty()) {
            di5.a aVar = oVar.f349498i;
            if (aVar != null && (imageFolderMgrView = (ImageFolderMgrView) aVar.invoke()) != null) {
                ht2.b bVar = oVar.f349502p;
                if (bVar == null) {
                    bVar = (ht2.b) ((ArrayList) list).get(0);
                }
                imageFolderMgrView.b(list, bVar);
            }
            String str2 = "";
            z0.v1(this.f349477a, kotlin.jvm.internal.o.b(oVar.M3(), "") ? ((ht2.b) ((ArrayList) list).get(0)).f264803a : oVar.M3(), z16, null, 4, null);
            if (!z16) {
                String strM3 = oVar.M3();
                ht2.b bVar2 = oVar.f349502p;
                if (bVar2 != null && (str = bVar2.f264805c) != null) {
                    str2 = str;
                }
                oVar.f349502p = oVar.L3(list, strM3, str2);
            }
        }
        m2.j(oVar.f349495f, "[MediaLoader.DataListener] onReady: " + result.size() + ", folderName: " + oVar.M3() + ", willNewFolder: " + z16, null);
    }

    @Override // gt2.o
    public void c() {
        AppCompatActivity activity = this.f349478b;
        kotlin.jvm.internal.o.g(activity, "activity");
        h0 h0Var = (h0) d05.z.f207384a.a(activity).a(h0.class);
        h0Var.getClass();
        m2.j(h0Var.f349442f, "disableShow force=true", null);
        h0Var.f349458y = true;
    }
}
