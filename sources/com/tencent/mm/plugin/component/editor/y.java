package com.tencent.mm.plugin.component.editor;

import android.view.MenuItem;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.GalleryTranslateReportStruct;
import com.tencent.mm.component.api.jumper.UICustomParam;
import com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider;
import com.tencent.mm.pluginsdk.ui.tools.g7;
import com.tencent.mm.sdk.platformtools.i9;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import java.util.Map;
import tw4.t4;
import wq4.zk0;

/* loaded from: classes13.dex */
public class y implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EditorImageUI f91239d;

    public y(EditorImageUI editorImageUI) {
        this.f91239d = editorImageUI;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        qp1.c cVar;
        zk0 zk0Var;
        int itemId = menuItem.getItemId();
        EditorImageUI editorImageUI = this.f91239d;
        if (itemId == 0) {
            int i17 = EditorImageUI.f91056y;
            editorImageUI.f91063n = editorImageUI.K6();
            ((ds2.b0) bv4.n0.c(ds2.b0.class)).getClass();
            ey4.a aVar = new ey4.a();
            aVar.s(editorImageUI.f91063n);
            ds2.b0 b0Var = (ds2.b0) bv4.n0.c(ds2.b0.class);
            ds2.r rVarA = ds2.r.a(1001);
            rVarA.f215819d.f215830a = 9;
            ((b45.d0) b0Var).da(editorImageUI, aVar, rVarA);
            return;
        }
        if (itemId == 1) {
            editorImageUI.getClass();
            return;
        }
        if (itemId == 2) {
            int i18 = EditorImageUI.f91056y;
            editorImageUI.getClass();
            j70.o oVar = (j70.o) bv4.n0.c(j70.o.class);
            String strK6 = editorImageUI.K6();
            AppCompatActivity context = editorImageUI.getContext();
            ((i70.e) oVar).getClass();
            g7.a(strK6, context);
            return;
        }
        if (itemId == 4) {
            if (i9.ContextTranslate.k(editorImageUI.getContext(), null)) {
                GalleryTranslateReportStruct galleryTranslateReportStruct = new GalleryTranslateReportStruct();
                galleryTranslateReportStruct.f55481e = 3L;
                galleryTranslateReportStruct.f55482f = 5L;
                int selectedItemPosition = editorImageUI.f91059g.getSelectedItemPosition();
                if (-1 != selectedItemPosition && (zk0Var = (cVar = (qp1.c) editorImageUI.f91060h.getItem(selectedItemPosition)).f338710m) != null) {
                    galleryTranslateReportStruct.q(zk0Var.f416107s);
                    galleryTranslateReportStruct.p(cVar.f338710m.f416111u);
                }
                galleryTranslateReportStruct.k();
                editorImageUI.f91068s.a();
                return;
            }
            return;
        }
        if (itemId != 5) {
            return;
        }
        int i19 = EditorImageUI.f91056y;
        String strK62 = editorImageUI.K6();
        m2.j("MicroMsg.Editor.EditorImageUI", "edit image path:%s msgId:%s", strK62, Long.valueOf(editorImageUI.f91062m));
        RecordConfigProvider recordConfigProviderB = RecordConfigProvider.b(strK62, "");
        recordConfigProviderB.F = 0;
        UICustomParam uICustomParam = new UICustomParam((go.a) null);
        Map map = uICustomParam.f61692h;
        Boolean bool = Boolean.TRUE;
        HashMap map2 = (HashMap) map;
        map2.put("plugin_filter", bool);
        map2.put("plugin_poi", bool);
        map2.put("plugin_tip", bool);
        map2.put("plugin_menu", bool);
        recordConfigProviderB.f146463o = uICustomParam;
        gi3.i.f247264a.f(editorImageUI.getContext(), 4369, R.anim.f34723e0, -1, recordConfigProviderB, 1, 2);
    }
}
