package com.tencent.mm.plugin.record.ui;

import android.view.MenuItem;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.GalleryTranslateReportStruct;
import com.tencent.mm.component.api.jumper.UICustomParam;
import com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider;
import com.tencent.mm.pluginsdk.ui.tools.g7;
import com.tencent.mm.sdk.platformtools.i9;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashMap;
import java.util.Map;
import tw4.t4;

/* loaded from: classes13.dex */
public class m1 implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RecordMsgImageUI f146228d;

    public m1(RecordMsgImageUI recordMsgImageUI) {
        this.f146228d = recordMsgImageUI;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        int itemId = menuItem.getItemId();
        RecordMsgImageUI recordMsgImageUI = this.f146228d;
        if (itemId == 0) {
            int i17 = RecordMsgImageUI.K;
            recordMsgImageUI.f146098q = recordMsgImageUI.N6();
            ((ds2.b0) bv4.n0.c(ds2.b0.class)).getClass();
            ey4.a aVar = new ey4.a();
            String str = recordMsgImageUI.f146098q;
            boolean z16 = x8.f182599a;
            aVar.s(str != null ? str : "");
            ((b45.d0) ((ds2.b0) bv4.n0.c(ds2.b0.class))).da(recordMsgImageUI, aVar, ds2.r.a(1001));
            return;
        }
        if (itemId == 1) {
            recordMsgImageUI.K6();
            return;
        }
        if (itemId == 2) {
            int i18 = RecordMsgImageUI.K;
            recordMsgImageUI.getClass();
            j70.o oVar = (j70.o) bv4.n0.c(j70.o.class);
            String strN6 = recordMsgImageUI.N6();
            AppCompatActivity context = recordMsgImageUI.getContext();
            ((i70.e) oVar).getClass();
            g7.a(strN6, context);
            return;
        }
        if (itemId == 4) {
            if (i9.ContextTranslate.k(recordMsgImageUI.getContext(), null)) {
                GalleryTranslateReportStruct galleryTranslateReportStruct = new GalleryTranslateReportStruct();
                galleryTranslateReportStruct.f55481e = 3L;
                galleryTranslateReportStruct.f55482f = 5L;
                int selectedItemPosition = recordMsgImageUI.f146093i.getSelectedItemPosition();
                if (-1 != selectedItemPosition) {
                    com.tencent.mm.plugin.fav.ui.gallery.c item = recordMsgImageUI.f146094m.getItem(selectedItemPosition);
                    galleryTranslateReportStruct.q(item.f());
                    galleryTranslateReportStruct.p(item.e());
                }
                galleryTranslateReportStruct.k();
                recordMsgImageUI.f146104w.a();
                return;
            }
            return;
        }
        if (itemId != 5) {
            return;
        }
        int i19 = RecordMsgImageUI.K;
        String strN62 = recordMsgImageUI.N6();
        m2.j("MicroMsg.ShowImageUI", "edit image path:%s msgId:%s", strN62, Long.valueOf(recordMsgImageUI.f146096o));
        RecordConfigProvider recordConfigProviderB = RecordConfigProvider.b(strN62, "");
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
        gi3.i.f247264a.f(recordMsgImageUI.getContext(), 4369, R.anim.f34723e0, -1, recordConfigProviderB, 1, 2);
    }
}
