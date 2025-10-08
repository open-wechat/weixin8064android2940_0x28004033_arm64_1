package u04;

import android.os.Bundle;
import com.tencent.mm.modelscan.ScanCodeInfo;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.tencent.mm.plugin.sns.model.g6;
import com.tencent.mm.plugin.sns.ui.SnsTimeLineUI;
import com.tencent.mm.plugin.sns.ui.SnsUploadUI;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.widget.multi_image.data.SnsPublishBaseMultiPicItem;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.vfs.w6;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlinx.coroutines.o2;
import kotlinx.coroutines.q2;
import wq4.i24;
import wq4.m61;
import wq4.mw5;

/* loaded from: classes4.dex */
public final class z0 extends t {
    public String A;
    public WXMediaMessage B;
    public int C;
    public tv0.w D;
    public int E;
    public String F;
    public boolean G;
    public boolean H;
    public String I;

    /* renamed from: J */
    public q2 f368902J;

    /* renamed from: n */
    public final v04.b f368903n;

    /* renamed from: o */
    public final HashMap f368904o;

    /* renamed from: p */
    public int f368905p;

    /* renamed from: q */
    public i24 f368906q;

    /* renamed from: r */
    public String f368907r;

    /* renamed from: s */
    public String f368908s;

    /* renamed from: t */
    public String f368909t;

    /* renamed from: u */
    public boolean f368910u;

    /* renamed from: v */
    public boolean f368911v;

    /* renamed from: w */
    public ScanCodeInfo f368912w;

    /* renamed from: x */
    public mw5 f368913x;

    /* renamed from: y */
    public HashMap f368914y;

    /* renamed from: z */
    public HashMap f368915z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z0(s04.b pcContext) {
        super(pcContext);
        kotlin.jvm.internal.o.g(pcContext, "pcContext");
        this.f368903n = new v04.b();
        this.f368904o = new HashMap();
        this.f368907r = "";
        this.f368908s = "";
        this.f368909t = "";
        this.A = "";
        this.E = 1;
        this.F = "";
        this.I = "";
    }

    public static /* synthetic */ boolean q(z0 z0Var, ArrayList arrayList, int i16, boolean z16, boolean z17, boolean z18, int i17, Object obj) {
        SnsMethodCalculate.markStartTimeMs("addPreviewImageList$default", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicModelPc");
        z0Var.p(arrayList, i16, z16, (i17 & 8) != 0 ? false : z17, (i17 & 16) != 0 ? false : z18);
        SnsMethodCalculate.markEndTimeMs("addPreviewImageList$default", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicModelPc");
        return true;
    }

    @Override // s04.a
    public ArrayList b() {
        SnsMethodCalculate.markStartTimeMs("dependComponents", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicModelPc");
        ArrayList arrayList = new ArrayList();
        arrayList.add(l());
        SnsMethodCalculate.markEndTimeMs("dependComponents", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicModelPc");
        return arrayList;
    }

    @Override // s04.a
    public String d() {
        SnsMethodCalculate.markStartTimeMs("getTag", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicModelPc");
        SnsMethodCalculate.markEndTimeMs("getTag", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicModelPc");
        return "SnsPublish.PicModelPc";
    }

    /* JADX WARN: Removed duplicated region for block: B:215:0x02a3  */
    @Override // s04.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean h(android.os.Bundle r20) {
        /*
            Method dump skipped, instructions count: 1312
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: u04.z0.h(android.os.Bundle):boolean");
    }

    @Override // s04.a
    public void i() {
        SnsMethodCalculate.markStartTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicModelPc");
        super.i();
        this.f368904o.clear();
        q2 q2Var = this.f368902J;
        if (q2Var != null) {
            o2.a(q2Var, null, 1, null);
        }
        this.f368902J = null;
        SnsMethodCalculate.markEndTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicModelPc");
    }

    public final boolean p(ArrayList paths, int i16, boolean z16, boolean z17, boolean z18) {
        SnsMethodCalculate.markStartTimeMs("addPreviewImageList", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicModelPc");
        kotlin.jvm.internal.o.g(paths, "paths");
        ArrayList arrayList = new ArrayList();
        Iterator it = paths.iterator();
        while (it.hasNext()) {
            arrayList.add(this.f368903n.c((String) it.next(), i16, z16));
        }
        r(arrayList, z16, z17, z18);
        SnsMethodCalculate.markEndTimeMs("addPreviewImageList", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicModelPc");
        return true;
    }

    public final boolean r(List list, boolean z16, boolean z17, boolean z18) {
        mw5 mw5Var;
        String str;
        eo.n nVar;
        String str2 = "addPreviewPublishPicItem";
        SnsMethodCalculate.markStartTimeMs("addPreviewPublishPicItem", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicModelPc");
        boolean z19 = true;
        if (list == null || list.isEmpty()) {
            f("no image selected");
            SnsMethodCalculate.markEndTimeMs("addPreviewPublishPicItem", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicModelPc");
            return true;
        }
        v04.b bVar = this.f368903n;
        if (bVar.f() >= 9) {
            SnsMethodCalculate.markEndTimeMs("addPreviewPublishPicItem", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicModelPc");
            return true;
        }
        MMActivity mMActivityC = c();
        Iterator it = list.iterator();
        boolean z26 = z16;
        while (it.hasNext()) {
            SnsPublishBaseMultiPicItem snsPublishBaseMultiPicItem = (SnsPublishBaseMultiPicItem) it.next();
            String strB = snsPublishBaseMultiPicItem.b();
            kotlin.jvm.internal.o.d(strB);
            if (w6.k(strB)) {
                if (SnsTimeLineUI.x7() && com.tencent.mm.plugin.sns.statistics.c0.f155083a.j(strB)) {
                    SnsMethodCalculate.markStartTimeMs("setPicSource", "com.tencent.mm.plugin.sns.ui.widget.multi_image.data.SnsPublishBaseMultiPicItem");
                    snsPublishBaseMultiPicItem.f161343e = z19 ? 1 : 0;
                    SnsMethodCalculate.markEndTimeMs("setPicSource", "com.tencent.mm.plugin.sns.ui.widget.multi_image.data.SnsPublishBaseMultiPicItem");
                    z26 = z19 ? 1 : 0;
                }
                ScanCodeInfo scanCodeInfo = z17 ? this.f368912w : null;
                if (z18) {
                    HashMap map = this.f368915z;
                    mw5Var = map != null ? (mw5) map.get(strB) : this.f368913x;
                } else {
                    mw5Var = null;
                }
                HashMap map2 = this.f368914y;
                m61 m61Var = map2 != null ? (m61) map2.get(strB) : null;
                SnsMethodCalculate.markStartTimeMs("addMedia", "com.tencent.mm.plugin.sns.ui.widget.multi_image.data.SnsPublicMultiPicWrapperItem");
                String strB2 = snsPublishBaseMultiPicItem.b();
                kotlin.jvm.internal.o.d(strB2);
                List list2 = bVar.f377731b;
                Iterator it5 = it;
                String strB3 = snsPublishBaseMultiPicItem.b();
                kotlin.jvm.internal.o.d(strB3);
                ((ArrayList) list2).add(strB3);
                bVar.f377730a.add(snsPublishBaseMultiPicItem);
                if (scanCodeInfo != null) {
                    str = str2;
                    m2.j("SnsPublish.MultiPicItem", "addMedia scanCodeInfo: %s, path: %s", scanCodeInfo, strB2);
                    bVar.f377733d.put(strB2, scanCodeInfo);
                } else {
                    str = str2;
                }
                if (mw5Var != null) {
                    m2.j("SnsPublish.MultiPicItem", "addMedia snsMediaEcsInfo:path: %s", strB2);
                    bVar.f377734e.put(strB2, mw5Var);
                }
                if (m61Var != null) {
                    m2.j("SnsPublish.MultiPicItem", "addMedia finderInfo:path: %s", strB2);
                    bVar.f377735f.put(strB2, m61Var);
                }
                bVar.f377732c.put(strB2, Boolean.valueOf(snsPublishBaseMultiPicItem.c() == 1));
                m2.j("addMedia: path:%s, filter:%b, isFromTakePicture:%b", strB2, Integer.valueOf(snsPublishBaseMultiPicItem.a()), Integer.valueOf(snsPublishBaseMultiPicItem.c()));
                SnsMethodCalculate.markEndTimeMs("addMedia", "com.tencent.mm.plugin.sns.ui.widget.multi_image.data.SnsPublicMultiPicWrapperItem");
                k().p(snsPublishBaseMultiPicItem);
                l().q(snsPublishBaseMultiPicItem);
                String strB4 = snsPublishBaseMultiPicItem.b();
                kotlin.jvm.internal.o.d(strB4);
                SnsMethodCalculate.markStartTimeMs("changeLatLongPath", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicModelPc");
                HashMap map3 = this.f368904o;
                if (map3.containsKey(strB) && (nVar = (eo.n) map3.get(strB)) != null) {
                }
                SnsMethodCalculate.markEndTimeMs("changeLatLongPath", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicModelPc");
                SnsMethodCalculate.markStartTimeMs("getPreviewViewPc", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicBasePc");
                c1 c1Var = (c1) ((oh5.n) this.f368864i).getValue();
                SnsMethodCalculate.markEndTimeMs("getPreviewViewPc", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicBasePc");
                c1Var.p();
                if (mMActivityC instanceof SnsUploadUI) {
                    ((SnsUploadUI) mMActivityC).i7();
                }
                n().p(snsPublishBaseMultiPicItem, z26);
                g6 g6Var = g6.f154420a;
                String strB5 = snsPublishBaseMultiPicItem.b();
                kotlin.jvm.internal.o.d(strB5);
                g6Var.d(strB, strB5);
                it = it5;
                str2 = str;
                z19 = true;
            }
        }
        SnsMethodCalculate.markEndTimeMs(str2, "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicModelPc");
        return true;
    }

    public final boolean s(List items, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("addPreviewPublishPicItems", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicModelPc");
        if (items == null || items.isEmpty()) {
            e("addItemList is empty");
            SnsMethodCalculate.markEndTimeMs("addPreviewPublishPicItems", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicModelPc");
            return false;
        }
        l0 l0VarK = k();
        l0VarK.getClass();
        SnsMethodCalculate.markStartTimeMs("addPublishItems", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicFileManagerPc");
        kotlin.jvm.internal.o.g(items, "items");
        Iterator it = items.iterator();
        while (it.hasNext()) {
            l0VarK.p((SnsPublishBaseMultiPicItem) it.next());
        }
        SnsMethodCalculate.markEndTimeMs("addPublishItems", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicFileManagerPc");
        this.f368903n.a(items);
        r0 r0VarL = l();
        r0VarL.getClass();
        SnsMethodCalculate.markStartTimeMs("addPublishItems", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicLivePhotoWorkPc");
        Iterator it5 = items.iterator();
        while (it5.hasNext()) {
            r0VarL.q((SnsPublishBaseMultiPicItem) it5.next());
        }
        SnsMethodCalculate.markEndTimeMs("addPublishItems", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicLivePhotoWorkPc");
        SnsMethodCalculate.markEndTimeMs("addPreviewPublishPicItems", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicModelPc");
        return true;
    }

    public final void t(String str, int i16) {
        SnsMethodCalculate.markStartTimeMs("dealOnePathLogic", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicModelPc");
        if (i16 == -1) {
            i16 = 0;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(str);
        p(arrayList, i16, this.H, true, true);
        SnsMethodCalculate.markEndTimeMs("dealOnePathLogic", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicModelPc");
    }

    public final WXMediaMessage u() {
        SnsMethodCalculate.markStartTimeMs("getMsg", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicModelPc");
        WXMediaMessage wXMediaMessage = this.B;
        SnsMethodCalculate.markEndTimeMs("getMsg", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicModelPc");
        return wXMediaMessage;
    }

    public final v04.b v() {
        SnsMethodCalculate.markStartTimeMs("getMultiPicWrapper", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicModelPc");
        SnsMethodCalculate.markEndTimeMs("getMultiPicWrapper", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicModelPc");
        return this.f368903n;
    }

    public final void w(SnsPublishBaseMultiPicItem snsPublishBaseMultiPicItem, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("removeItem", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicModelPc");
        StringBuilder sb6 = new StringBuilder("removeItem type: ");
        sb6.append(snsPublishBaseMultiPicItem.d());
        sb6.append(" imgPath: ");
        String strB = snsPublishBaseMultiPicItem.b();
        kotlin.jvm.internal.o.d(strB);
        sb6.append(strB);
        f(sb6.toString());
        v04.b bVar = this.f368903n;
        bVar.getClass();
        SnsMethodCalculate.markStartTimeMs("removeItem", "com.tencent.mm.plugin.sns.ui.widget.multi_image.data.SnsPublicMultiPicWrapperItem");
        m2.j("SnsPublish.MultiPicItem", "removeItem >> " + snsPublishBaseMultiPicItem.b(), null);
        bVar.f377730a.remove(snsPublishBaseMultiPicItem);
        List list = bVar.f377731b;
        String strB2 = snsPublishBaseMultiPicItem.b();
        kotlin.jvm.internal.o.d(strB2);
        ((ArrayList) list).remove(strB2);
        HashMap map = bVar.f377733d;
        String strB3 = snsPublishBaseMultiPicItem.b();
        kotlin.jvm.internal.o.d(strB3);
        map.remove(strB3);
        HashMap map2 = bVar.f377732c;
        String strB4 = snsPublishBaseMultiPicItem.b();
        kotlin.jvm.internal.o.d(strB4);
        map2.remove(strB4);
        HashMap map3 = bVar.f377734e;
        String strB5 = snsPublishBaseMultiPicItem.b();
        kotlin.jvm.internal.o.d(strB5);
        map3.remove(strB5);
        HashMap map4 = bVar.f377735f;
        String strB6 = snsPublishBaseMultiPicItem.b();
        kotlin.jvm.internal.o.d(strB6);
        map4.remove(strB6);
        SnsMethodCalculate.markEndTimeMs("removeItem", "com.tencent.mm.plugin.sns.ui.widget.multi_image.data.SnsPublicMultiPicWrapperItem");
        if (snsPublishBaseMultiPicItem.d() == 6) {
            l().r(snsPublishBaseMultiPicItem);
        } else {
            k().q(snsPublishBaseMultiPicItem);
        }
        SnsMethodCalculate.markEndTimeMs("removeItem", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicModelPc");
    }

    public final boolean x(Bundle bundle) {
        Collection collectionI0;
        SnsMethodCalculate.markStartTimeMs("tryGetLatLongListFromExtra", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicModelPc");
        if (bundle == null) {
            SnsMethodCalculate.markEndTimeMs("tryGetLatLongListFromExtra", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicModelPc");
            return false;
        }
        ArrayList<String> stringArrayList = bundle.getStringArrayList("sns_media_latlong_list");
        if (stringArrayList == null) {
            SnsMethodCalculate.markEndTimeMs("tryGetLatLongListFromExtra", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicModelPc");
            return false;
        }
        Iterator<String> it = stringArrayList.iterator();
        while (it.hasNext()) {
            String next = it.next();
            kotlin.jvm.internal.o.d(next);
            List listE = new wk5.t("\n").e(next, 0);
            if (listE.isEmpty()) {
                collectionI0 = ph5.p0.f327427d;
            } else {
                ListIterator listIterator = listE.listIterator(listE.size());
                while (listIterator.hasPrevious()) {
                    if (!(((String) listIterator.previous()).length() == 0)) {
                        collectionI0 = ph5.n0.I0(listE, listIterator.nextIndex() + 1);
                        break;
                    }
                }
                collectionI0 = ph5.p0.f327427d;
            }
            String[] strArr = (String[]) collectionI0.toArray(new String[0]);
            if (3 != strArr.length) {
                e("invalid params");
                SnsMethodCalculate.markEndTimeMs("tryGetLatLongListFromExtra", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicModelPc");
                return true;
            }
            try {
                HashMap map = this.f368904o;
                String str = strArr[0];
                int length = str.length() - 1;
                int i16 = 0;
                boolean z16 = false;
                while (i16 <= length) {
                    boolean z17 = kotlin.jvm.internal.o.i(str.charAt(!z16 ? i16 : length), 32) <= 0;
                    if (z16) {
                        if (!z17) {
                            break;
                        }
                        length--;
                    } else if (z17) {
                        i16++;
                    } else {
                        z16 = true;
                    }
                }
                map.put(str.subSequence(i16, length + 1).toString(), new eo.n(x8.F(strArr[1], 0.0d), x8.F(strArr[2], 0.0d), 0.0d));
            } catch (NumberFormatException e16) {
                e(e16.toString());
            }
        }
        SnsMethodCalculate.markEndTimeMs("tryGetLatLongListFromExtra", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicModelPc");
        return true;
    }
}
