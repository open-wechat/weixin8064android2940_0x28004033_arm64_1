package u04;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.SnsTimeLineUI;
import com.tencent.mm.plugin.sns.ui.SnsUploadBrowseUI;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.t4;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.widget.dialog.i1;
import java.util.ArrayList;
import rg0.j1;
import tw4.u7;

/* loaded from: classes4.dex */
public final class b1 extends t4 {

    /* renamed from: a */
    public final /* synthetic */ c1 f368807a;

    public b1(c1 c1Var) {
        this.f368807a = c1Var;
    }

    @Override // com.tencent.mm.plugin.sns.ui.t4
    public void a(int i16) throws ClassNotFoundException {
        SnsMethodCalculate.markStartTimeMs("onItemClick", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicPreviewViewPc$previewImageClick$1");
        c1 c1Var = this.f368807a;
        c1Var.f("onItemClick : " + i16);
        if (i16 < 0) {
            e eVar = (e) c1Var.a(e.class);
            eVar.getClass();
            SnsMethodCalculate.markStartTimeMs("onClickAdd", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicAddItemClickPc");
            if (!j1.u().l()) {
                u7.k(eVar.c(), null);
                SnsMethodCalculate.markEndTimeMs("onClickAdd", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicAddItemClickPc");
            } else if (eVar.m().v().f() >= 9) {
                tw4.e1.i(eVar.c(), R.string.jgz, R.string.yv);
                SnsMethodCalculate.markEndTimeMs("onClickAdd", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicAddItemClickPc");
            } else {
                if (SnsTimeLineUI.x7()) {
                    SnsMethodCalculate.markStartTimeMs("getGoAlbumPc", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicBasePc");
                    m0 m0Var = (m0) ((oh5.n) eVar.f368863h).getValue();
                    SnsMethodCalculate.markEndTimeMs("getGoAlbumPc", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicBasePc");
                    m0Var.p();
                } else {
                    SnsMethodCalculate.markStartTimeMs("showAddPicDialog", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicAddItemClickPc");
                    eVar.f("showAddPicDialog: ");
                    try {
                        i1 i1Var = new i1((Context) eVar.c(), 1, false);
                        i1Var.f198461i = new c(eVar);
                        i1Var.f198469q = new d(eVar);
                        i1Var.u();
                    } catch (Exception e16) {
                        eVar.e("showAddPicDialog exception >> " + e16.getMessage());
                    }
                    SnsMethodCalculate.markEndTimeMs("showAddPicDialog", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicAddItemClickPc");
                }
                SnsMethodCalculate.markEndTimeMs("onClickAdd", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicAddItemClickPc");
            }
        } else {
            Intent intent = new Intent();
            SnsMethodCalculate.markStartTimeMs("access$getContext", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicPreviewViewPc");
            MMActivity mMActivityC = c1Var.c();
            SnsMethodCalculate.markEndTimeMs("access$getContext", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicPreviewViewPc");
            intent.setClass(mMActivityC, SnsUploadBrowseUI.class);
            intent.putExtra("sns_gallery_position", i16);
            intent.putParcelableArrayListExtra("sns_temp_multi_pic_items", new ArrayList<>(c1Var.m().v().e()));
            intent.putExtra("key_from_scene", 7);
            SnsMethodCalculate.markStartTimeMs("access$getContext", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicPreviewViewPc");
            MMActivity mMActivityC2 = c1Var.c();
            SnsMethodCalculate.markEndTimeMs("access$getContext", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicPreviewViewPc");
            mMActivityC2.startActivityForResult(intent, 7);
        }
        SnsMethodCalculate.markEndTimeMs("onItemClick", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicPreviewViewPc$previewImageClick$1");
    }
}
