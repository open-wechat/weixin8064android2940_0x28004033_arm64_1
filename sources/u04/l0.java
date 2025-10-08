package u04;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.widget.multi_image.data.SnsPublishBaseMultiPicItem;
import com.tencent.mm.plugin.sns.ui.widget.multi_image.data.SnsPublishLivePhotoItem;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import vj.m9;
import vj.v7;
import wq4.m61;
import wq4.mw5;

/* loaded from: classes4.dex */
public final class l0 extends t {

    /* renamed from: n */
    public final String f368839n;

    /* renamed from: o */
    public final ArrayList f368840o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l0(s04.b pcContext) {
        super(pcContext);
        kotlin.jvm.internal.o.g(pcContext, "pcContext");
        this.f368839n = z04.c.f440988a.a();
        this.f368840o = new ArrayList();
    }

    @Override // s04.a
    public String d() {
        SnsMethodCalculate.markStartTimeMs("getTag", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicFileManagerPc");
        SnsMethodCalculate.markEndTimeMs("getTag", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicFileManagerPc");
        return "SnsPublish.PicFileManagerPc";
    }

    @Override // s04.a
    public void i() {
        SnsMethodCalculate.markStartTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicFileManagerPc");
        super.i();
        StringBuilder sb6 = new StringBuilder("markToDeleteDirLivePhotoItemSize: ");
        ArrayList arrayList = this.f368840o;
        sb6.append(arrayList.size());
        f(sb6.toString());
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ah0.v.v(new j0((SnsPublishLivePhotoItem) it.next()));
        }
        arrayList.clear();
        SnsMethodCalculate.markEndTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicFileManagerPc");
    }

    public final void p(SnsPublishBaseMultiPicItem item) {
        String str;
        String str2;
        String string;
        SnsMethodCalculate.markStartTimeMs("addPublishItem", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicFileManagerPc");
        kotlin.jvm.internal.o.g(item, "item");
        f("addPublishItem >> picType: " + item.d() + " source: " + item.c());
        if (item.d() == 1) {
            if (item.c() == 1) {
                y04.a aVar = y04.a.f428624a;
                SnsMethodCalculate.markStartTimeMs("getCaptureImageCopyPath", "com.tencent.mm.plugin.sns.ui.widget.multi_image.util.MultiPicFileHelper");
                StringBuilder sb6 = new StringBuilder();
                sb6.append(y04.a.f428625b);
                sb6.append("pre_temp_sns_pic");
                StringBuilder sb7 = new StringBuilder();
                String strB = item.b();
                kotlin.jvm.internal.o.d(strB);
                sb7.append(strB);
                sb7.append(System.currentTimeMillis());
                byte[] bytes = sb7.toString().getBytes(wk5.c.f393260a);
                kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
                sb6.append(rj.k.g(bytes));
                string = sb6.toString();
                SnsMethodCalculate.markEndTimeMs("getCaptureImageCopyPath", "com.tencent.mm.plugin.sns.ui.widget.multi_image.util.MultiPicFileHelper");
            } else {
                y04.a aVar2 = y04.a.f428624a;
                SnsMethodCalculate.markStartTimeMs("getAlbumImageCopyPath", "com.tencent.mm.plugin.sns.ui.widget.multi_image.util.MultiPicFileHelper");
                StringBuilder sb8 = new StringBuilder();
                sb8.append(y04.a.f428625b);
                sb8.append("pre_temp_sns_photo");
                StringBuilder sb9 = new StringBuilder();
                String strB2 = item.b();
                kotlin.jvm.internal.o.d(strB2);
                sb9.append(strB2);
                sb9.append(System.currentTimeMillis());
                byte[] bytes2 = sb9.toString().getBytes(wk5.c.f393260a);
                kotlin.jvm.internal.o.f(bytes2, "getBytes(...)");
                sb8.append(rj.k.g(bytes2));
                string = sb8.toString();
                SnsMethodCalculate.markEndTimeMs("getAlbumImageCopyPath", "com.tencent.mm.plugin.sns.ui.widget.multi_image.util.MultiPicFileHelper");
            }
            y04.a aVar3 = y04.a.f428624a;
            String strB3 = item.b();
            kotlin.jvm.internal.o.d(strB3);
            long jD = aVar3.d(strB3, string);
            f("copy img path ret: " + jD);
            if (jD <= 0) {
                str2 = "addPublishItem";
                SnsMethodCalculate.markEndTimeMs(str2, "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicFileManagerPc");
            }
            v04.b bVarV = m().v();
            String strB4 = item.b();
            bVarV.getClass();
            SnsMethodCalculate.markStartTimeMs("updateMediaPath", "com.tencent.mm.plugin.sns.ui.widget.multi_image.data.SnsPublicMultiPicWrapperItem");
            if (x8.K0(strB4)) {
                str = "addPublishItem";
            } else {
                HashMap map = bVarV.f377734e;
                mw5 mw5Var = (mw5) map.get(strB4);
                if (mw5Var != null) {
                    str = "addPublishItem";
                    m2.j("SnsPublish.MultiPicItem", "addMedia snsMediaEcsInfo:pathFrom:" + strB4 + " pathTo:" + string, null);
                    map.put(string, mw5Var);
                } else {
                    str = "addPublishItem";
                }
                HashMap map2 = bVarV.f377735f;
                m61 m61Var = (m61) map2.get(strB4);
                if (m61Var != null) {
                    m2.j("SnsPublish.MultiPicItem", "addMedia finderInfo:pathFrom:" + strB4 + " pathTo:" + string, null);
                    map2.put(string, m61Var);
                }
            }
            SnsMethodCalculate.markEndTimeMs("updateMediaPath", "com.tencent.mm.plugin.sns.ui.widget.multi_image.data.SnsPublicMultiPicWrapperItem");
            SnsMethodCalculate.markStartTimeMs("setImagePath", "com.tencent.mm.plugin.sns.ui.widget.multi_image.data.SnsPublishBaseMultiPicItem");
            item.f161342d = string;
            SnsMethodCalculate.markEndTimeMs("setImagePath", "com.tencent.mm.plugin.sns.ui.widget.multi_image.data.SnsPublishBaseMultiPicItem");
        } else {
            str = "addPublishItem";
            if (item.d() == 6) {
                y04.a aVar4 = y04.a.f428624a;
                SnsMethodCalculate.markStartTimeMs("getLivePhotoImgCopyPath", "com.tencent.mm.plugin.sns.ui.widget.multi_image.util.MultiPicFileHelper");
                SnsPublishLivePhotoItem snsPublishLivePhotoItem = (SnsPublishLivePhotoItem) item;
                String strB5 = aVar4.b(snsPublishLivePhotoItem);
                StringBuilder sb10 = new StringBuilder();
                sb10.append(strB5);
                sb10.append("pre_temp_sns_live_photo");
                StringBuilder sb11 = new StringBuilder();
                String strB6 = item.b();
                kotlin.jvm.internal.o.d(strB6);
                sb11.append(strB6);
                sb11.append(System.currentTimeMillis());
                String string2 = sb11.toString();
                Charset charset = wk5.c.f393260a;
                byte[] bytes3 = string2.getBytes(charset);
                kotlin.jvm.internal.o.f(bytes3, "getBytes(...)");
                sb10.append(rj.k.g(bytes3));
                String string3 = sb10.toString();
                SnsMethodCalculate.markEndTimeMs("getLivePhotoImgCopyPath", "com.tencent.mm.plugin.sns.ui.widget.multi_image.util.MultiPicFileHelper");
                String strB7 = item.b();
                kotlin.jvm.internal.o.d(strB7);
                long jD2 = aVar4.d(strB7, string3);
                f("copy img path ret: " + jD2);
                if (jD2 > 0) {
                    SnsMethodCalculate.markStartTimeMs("setImagePath", "com.tencent.mm.plugin.sns.ui.widget.multi_image.data.SnsPublishBaseMultiPicItem");
                    item.f161342d = string3;
                    SnsMethodCalculate.markEndTimeMs("setImagePath", "com.tencent.mm.plugin.sns.ui.widget.multi_image.data.SnsPublishBaseMultiPicItem");
                }
                boolean zI = snsPublishLivePhotoItem.i();
                SnsMethodCalculate.markStartTimeMs("isRemuxFinish", "com.tencent.mm.plugin.sns.ui.widget.multi_image.data.SnsPublishLivePhotoItem");
                boolean z16 = snsPublishLivePhotoItem.f161353q == 1 && w6.k(snsPublishLivePhotoItem.f161350n);
                SnsMethodCalculate.markEndTimeMs("isRemuxFinish", "com.tencent.mm.plugin.sns.ui.widget.multi_image.data.SnsPublishLivePhotoItem");
                f("mediaId: " + snsPublishLivePhotoItem.f() + " isParseFinish: " + zI + " isRemuxFinish: " + z16);
                if (zI) {
                    String strC = aVar4.c(snsPublishLivePhotoItem);
                    String strH = snsPublishLivePhotoItem.h();
                    kotlin.jvm.internal.o.d(strH);
                    long jD3 = aVar4.d(strH, strC);
                    f("copy parse video path ret: " + jD3);
                    if (jD3 > 0) {
                        SnsMethodCalculate.markStartTimeMs("setVideoPath", "com.tencent.mm.plugin.sns.ui.widget.multi_image.data.SnsPublishLivePhotoItem");
                        snsPublishLivePhotoItem.f161349m = strC;
                        SnsMethodCalculate.markEndTimeMs("setVideoPath", "com.tencent.mm.plugin.sns.ui.widget.multi_image.data.SnsPublishLivePhotoItem");
                    }
                } else {
                    String strC2 = aVar4.c(snsPublishLivePhotoItem);
                    SnsMethodCalculate.markStartTimeMs("setVideoPath", "com.tencent.mm.plugin.sns.ui.widget.multi_image.data.SnsPublishLivePhotoItem");
                    snsPublishLivePhotoItem.f161349m = strC2;
                    SnsMethodCalculate.markEndTimeMs("setVideoPath", "com.tencent.mm.plugin.sns.ui.widget.multi_image.data.SnsPublishLivePhotoItem");
                    SnsMethodCalculate.markStartTimeMs("getLivePhotoTempParsePath", "com.tencent.mm.plugin.sns.ui.widget.multi_image.util.MultiPicFileHelper");
                    String strAa = ((br.s) ((v7) bv4.n0.c(v7.class))).aa(m9.f383185e, String.valueOf(snsPublishLivePhotoItem.f()));
                    SnsMethodCalculate.markEndTimeMs("getLivePhotoTempParsePath", "com.tencent.mm.plugin.sns.ui.widget.multi_image.util.MultiPicFileHelper");
                    SnsMethodCalculate.markStartTimeMs("setTempVideoPath", "com.tencent.mm.plugin.sns.ui.widget.multi_image.data.SnsPublishLivePhotoItem");
                    snsPublishLivePhotoItem.f161355s = strAa;
                    SnsMethodCalculate.markEndTimeMs("setTempVideoPath", "com.tencent.mm.plugin.sns.ui.widget.multi_image.data.SnsPublishLivePhotoItem");
                }
                if (!z16) {
                    SnsMethodCalculate.markStartTimeMs("getLivePhotoRemuxPath", "com.tencent.mm.plugin.sns.ui.widget.multi_image.util.MultiPicFileHelper");
                    String strB8 = aVar4.b(snsPublishLivePhotoItem);
                    StringBuilder sb12 = new StringBuilder();
                    sb12.append(strB8);
                    sb12.append("pre_temp_sns_live_photo_remux_");
                    StringBuilder sb13 = new StringBuilder();
                    String strB9 = snsPublishLivePhotoItem.b();
                    kotlin.jvm.internal.o.d(strB9);
                    sb13.append(strB9);
                    sb13.append(System.currentTimeMillis());
                    byte[] bytes4 = sb13.toString().getBytes(charset);
                    kotlin.jvm.internal.o.f(bytes4, "getBytes(...)");
                    sb12.append(rj.k.g(bytes4));
                    String string4 = sb12.toString();
                    SnsMethodCalculate.markEndTimeMs("getLivePhotoRemuxPath", "com.tencent.mm.plugin.sns.ui.widget.multi_image.util.MultiPicFileHelper");
                    SnsMethodCalculate.markStartTimeMs("setRemuxPath", "com.tencent.mm.plugin.sns.ui.widget.multi_image.data.SnsPublishLivePhotoItem");
                    snsPublishLivePhotoItem.f161350n = string4;
                    SnsMethodCalculate.markEndTimeMs("setRemuxPath", "com.tencent.mm.plugin.sns.ui.widget.multi_image.data.SnsPublishLivePhotoItem");
                    SnsMethodCalculate.markStartTimeMs("getLivePhotoRemuxThumbPath", "com.tencent.mm.plugin.sns.ui.widget.multi_image.util.MultiPicFileHelper");
                    String strB10 = aVar4.b(snsPublishLivePhotoItem);
                    StringBuilder sb14 = new StringBuilder();
                    sb14.append(strB10);
                    sb14.append("pre_temp_sns_live_photo_remux_thumb_");
                    StringBuilder sb15 = new StringBuilder();
                    String strB11 = snsPublishLivePhotoItem.b();
                    kotlin.jvm.internal.o.d(strB11);
                    sb15.append(strB11);
                    sb15.append(System.currentTimeMillis());
                    byte[] bytes5 = sb15.toString().getBytes(charset);
                    kotlin.jvm.internal.o.f(bytes5, "getBytes(...)");
                    sb14.append(rj.k.g(bytes5));
                    String string5 = sb14.toString();
                    SnsMethodCalculate.markEndTimeMs("getLivePhotoRemuxThumbPath", "com.tencent.mm.plugin.sns.ui.widget.multi_image.util.MultiPicFileHelper");
                    SnsMethodCalculate.markStartTimeMs("setRemuxThumbPath", "com.tencent.mm.plugin.sns.ui.widget.multi_image.data.SnsPublishLivePhotoItem");
                    snsPublishLivePhotoItem.f161351o = string5;
                    SnsMethodCalculate.markEndTimeMs("setRemuxThumbPath", "com.tencent.mm.plugin.sns.ui.widget.multi_image.data.SnsPublishLivePhotoItem");
                }
            }
        }
        str2 = str;
        SnsMethodCalculate.markEndTimeMs(str2, "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicFileManagerPc");
    }

    public final void q(SnsPublishBaseMultiPicItem item) {
        SnsMethodCalculate.markStartTimeMs("removePublishItem", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicFileManagerPc");
        kotlin.jvm.internal.o.g(item, "item");
        f("removePublishItem >> " + item.d());
        ah0.v.v(new k0(item));
        SnsMethodCalculate.markEndTimeMs("removePublishItem", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicFileManagerPc");
    }
}
