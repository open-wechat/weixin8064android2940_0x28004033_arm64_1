package com.tencent.mm.plugin.sns.ui;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Point;
import android.util.DisplayMetrics;
import android.util.Pair;
import android.util.SparseArray;
import android.view.View;
import android.widget.FrameLayout;
import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.protocal.protobuf.TimeLineObject;
import com.tencent.mm.ui.widget.QFadeImageView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import wq4.q84;
import wq4.s84;

/* loaded from: classes4.dex */
public class sk {

    /* renamed from: d, reason: collision with root package name */
    public static final int[] f160586d = {0, 0, 1, 3, 6, 9};

    /* renamed from: e, reason: collision with root package name */
    public static final int[] f160587e = {R.id.f39597q3};

    /* renamed from: f, reason: collision with root package name */
    public static final int[] f160588f = {R.id.f39597q3, R.id.f39598q4, R.id.f39599q5};

    /* renamed from: g, reason: collision with root package name */
    public static final int[] f160589g = {R.id.f39597q3, R.id.f39598q4, R.id.f39599q5, R.id.f39600q6, R.id.f39601q7, R.id.f39602q8};

    /* renamed from: h, reason: collision with root package name */
    public static final int[] f160590h = {R.id.f39597q3, R.id.f39598q4, R.id.f39599q5, R.id.f39600q6, R.id.f39601q7, R.id.f39602q8, R.id.f39603q9, R.id.q_, R.id.f39604qa};

    /* renamed from: i, reason: collision with root package name */
    public static double f160591i = -1.0d;

    /* renamed from: j, reason: collision with root package name */
    public static double f160592j = -1.0d;

    /* renamed from: k, reason: collision with root package name */
    public static double f160593k = -1.0d;

    /* renamed from: l, reason: collision with root package name */
    public static boolean f160594l;

    /* renamed from: a, reason: collision with root package name */
    public final Context f160595a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f160596b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f160597c;

    public sk(Context context) {
        new LinkedList();
        this.f160596b = nr3.a0.a();
        this.f160597c = nr3.a0.b();
        this.f160595a = context;
        SnsMethodCalculate.markStartTimeMs("updateScreenSize", "com.tencent.mm.plugin.sns.ui.SnsMultiLineImageLineMgr");
        if (context instanceof Activity) {
            DisplayMetrics displayMetrics = new DisplayMetrics();
            ((Activity) context).getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
            Point point = new Point();
            point.x = displayMetrics.widthPixels;
            point.y = displayMetrics.heightPixels;
            com.tencent.mm.plugin.sns.model.l4.Md(point);
        }
        SnsMethodCalculate.markEndTimeMs("updateScreenSize", "com.tencent.mm.plugin.sns.ui.SnsMultiLineImageLineMgr");
        f160594l = 1 == ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_sns_group_download, 0);
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
    }

    public static Pair a(s84 s84Var, double d16, double d17, Context context, SnsInfo snsInfo, boolean z16) {
        double dIntValue;
        double dIntValue2;
        SnsMethodCalculate.markStartTimeMs("getCalculatedWH", "com.tencent.mm.plugin.sns.ui.SnsMultiLineImageLineMgr");
        if (f160591i < 0.0d) {
            f160591i = com.tencent.mm.sdk.platformtools.j.d(context, 160.0f);
            f160592j = com.tencent.mm.sdk.platformtools.j.d(context, 200.0f);
            f160593k = com.tencent.mm.sdk.platformtools.j.d(context, 44.0f);
            com.tencent.mm.sdk.platformtools.j.d(context, 66.0f);
            com.tencent.mm.sdk.platformtools.j.d(context, 300.0f);
        }
        if (z16 && snsInfo != null && snsInfo.isAd() && snsInfo.getAdXml().isShowPlayIconOnCover()) {
            Pair pairJ = tv0.y.j((int) d16, (int) d17, context, false);
            dIntValue = ((Integer) pairJ.first).intValue();
            dIntValue2 = ((Integer) pairJ.second).intValue();
        } else {
            if (d16 <= 0.0d || d17 <= 0.0d) {
                dIntValue = f160591i;
                dIntValue2 = dIntValue;
            } else {
                double d18 = f160592j;
                double dMin = Math.min(d18 / d16, d18 / d17);
                dIntValue = d16 * dMin;
                dIntValue2 = d17 * dMin;
                double d19 = f160593k;
                if (dIntValue < d19) {
                    double d26 = (d19 * 1.0d) / dIntValue;
                    dIntValue *= d26;
                    dIntValue2 *= d26;
                }
                if (dIntValue2 < d19) {
                    double d27 = (d19 * 1.0d) / dIntValue2;
                    dIntValue *= d27;
                    dIntValue2 *= d27;
                }
                double d28 = f160592j;
                if (dIntValue > d28) {
                    dIntValue = d28;
                }
                if (dIntValue2 > d28) {
                    dIntValue2 = d28;
                }
            }
            if (dIntValue < 1.0d) {
                dIntValue = 1.0d;
            }
            if (dIntValue2 < 1.0d) {
                dIntValue2 = 1.0d;
            }
            if (s84Var != null) {
                float f16 = s84Var.f409681d;
                if (f16 > 0.0f) {
                    float f17 = s84Var.f409682e;
                    if (f17 > 0.0f) {
                        dIntValue = f16;
                        dIntValue2 = f17;
                    }
                }
            }
        }
        Pair pair = new Pair(Double.valueOf(dIntValue), Double.valueOf(dIntValue2));
        SnsMethodCalculate.markEndTimeMs("getCalculatedWH", "com.tencent.mm.plugin.sns.ui.SnsMultiLineImageLineMgr");
        return pair;
    }

    public static boolean b() {
        SnsMethodCalculate.markStartTimeMs("groupDownloadEnable", "com.tencent.mm.plugin.sns.ui.SnsMultiLineImageLineMgr");
        if (CdnLogic.allowBatchImageDownload() && f160594l) {
            SnsMethodCalculate.markEndTimeMs("groupDownloadEnable", "com.tencent.mm.plugin.sns.ui.SnsMultiLineImageLineMgr");
            return true;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsMultiLineImageLineMgr", "groupDownloadDisable!!!", null);
        SnsMethodCalculate.markEndTimeMs("groupDownloadEnable", "com.tencent.mm.plugin.sns.ui.SnsMultiLineImageLineMgr");
        return false;
    }

    public void c(PhotosContent photosContent, TimeLineObject timeLineObject, String str, View.OnClickListener onClickListener, View.OnLongClickListener onLongClickListener, int i16, int i17, int i18, boolean z16, boolean z17, com.tencent.mm.storage.w6 w6Var, boolean z18) {
        SnsMethodCalculate.markStartTimeMs("setHbImages", "com.tencent.mm.plugin.sns.ui.SnsMultiLineImageLineMgr");
        int[] iArr = (i17 == 2 || i17 == 10) ? f160587e : i17 == 3 ? f160588f : i17 == 4 ? f160589g : f160590h;
        LinkedList linkedList = timeLineObject.ContentObj.f408750h;
        if (f160591i < 0.0d) {
            Context context = this.f160595a;
            f160591i = com.tencent.mm.sdk.platformtools.j.d(context, 160.0f);
            f160592j = com.tencent.mm.sdk.platformtools.j.d(context, 200.0f);
            f160593k = com.tencent.mm.sdk.platformtools.j.d(context, 44.0f);
            com.tencent.mm.sdk.platformtools.j.d(context, 66.0f);
            com.tencent.mm.sdk.platformtools.j.d(context, 300.0f);
        }
        int size = linkedList.size();
        if (size == 0) {
            for (int i19 = 0; i19 < iArr.length; i19++) {
                com.tencent.mm.plugin.sns.model.l4.Na().Q(photosContent.g(i19));
                photosContent.g(i19).setPosition(i18);
            }
            photosContent.setVisibility(8);
            SnsMethodCalculate.markEndTimeMs("setHbImages", "com.tencent.mm.plugin.sns.ui.SnsMultiLineImageLineMgr");
            return;
        }
        photosContent.setVisibility(0);
        if (size != 1) {
            SnsMethodCalculate.markEndTimeMs("setHbImages", "com.tencent.mm.plugin.sns.ui.SnsMultiLineImageLineMgr");
            return;
        }
        for (int i26 = 1; i26 < iArr.length; i26++) {
            TagImageView tagImageViewG = photosContent.g(i26);
            tagImageViewG.setVisibility(8);
            com.tencent.mm.plugin.sns.model.l4.Na().Q(tagImageViewG);
            photosContent.g(i26).setPosition(i18);
        }
        photosContent.g(0).setVisibility(0);
        e((q84) linkedList.get(0), photosContent.g(0), str, i16, i18, z17, w6Var, i17, z18, null, (MaskImageWithLivePhotoTagView) photosContent.f(0));
        SnsMethodCalculate.markEndTimeMs("setHbImages", "com.tencent.mm.plugin.sns.ui.SnsMultiLineImageLineMgr");
    }

    public void d(PhotosContent photosContent, TimeLineObject timeLineObject, String str, View.OnClickListener onClickListener, View.OnLongClickListener onLongClickListener, int i16, int i17, int i18, boolean z16, boolean z17, com.tencent.mm.storage.w6 w6Var, List list, String str2, SnsInfo snsInfo) throws Resources.NotFoundException {
        int i19;
        com.tencent.mm.plugin.sns.model.k0 k0Var;
        qh qhVar;
        TagImageView tagImageView;
        qh qhVar2;
        int i26;
        boolean z18;
        int i27;
        TagImageView tagImageView2;
        boolean z19;
        ArrayList arrayList;
        com.tencent.mm.plugin.sns.model.k0 k0Var2;
        LinkedList linkedList;
        SparseArray sparseArray;
        SparseArray sparseArray2;
        String str3 = str;
        boolean z26 = z17;
        SnsMethodCalculate.markStartTimeMs("setImages", "com.tencent.mm.plugin.sns.ui.SnsMultiLineImageLineMgr");
        int[] iArr = (i17 == 2 || i17 == 10 || i17 == 13) ? f160587e : i17 == 3 ? f160588f : i17 == 4 ? f160589g : f160590h;
        LinkedList linkedList2 = timeLineObject.ContentObj.f408750h;
        if (f160591i < 0.0d) {
            Context context = this.f160595a;
            f160591i = com.tencent.mm.sdk.platformtools.j.d(context, 160.0f);
            f160592j = com.tencent.mm.sdk.platformtools.j.d(context, 200.0f);
            f160593k = com.tencent.mm.sdk.platformtools.j.d(context, 44.0f);
            com.tencent.mm.sdk.platformtools.j.d(context, 66.0f);
            com.tencent.mm.sdk.platformtools.j.d(context, 300.0f);
        }
        int size = linkedList2.size();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsMultiLineImageLineMgr", "snsid:%s  size:%d", snsInfo.getSnsId(), Integer.valueOf(size));
        int i28 = 0;
        if (size == 0) {
            while (i28 < iArr.length) {
                com.tencent.mm.plugin.sns.model.l4.Na().Q(photosContent.g(i28));
                photosContent.g(i28).setPosition(i18);
                i28++;
            }
            photosContent.setVisibility(8);
            SnsMethodCalculate.markEndTimeMs("setImages", "com.tencent.mm.plugin.sns.ui.SnsMultiLineImageLineMgr");
            return;
        }
        photosContent.setParentImageViewWidth(com.tencent.mm.plugin.sns.model.l4.Ra());
        photosContent.setVisibility(0);
        int i29 = 1;
        if (size == 1) {
            while (i29 < iArr.length) {
                TagImageView tagImageViewG = photosContent.g(i29);
                View viewF = photosContent.f(i29);
                if (viewF != null) {
                    ArrayList arrayList2 = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList2.add(8);
                    Collections.reverse(arrayList2);
                    ie0.a.d(viewF, arrayList2.toArray(), "com/tencent/mm/plugin/sns/ui/SnsMultiLineImageLineMgr", "setImages", "(Lcom/tencent/mm/plugin/sns/ui/PhotosContent;Lcom/tencent/mm/protocal/protobuf/TimeLineObject;Ljava/lang/String;Landroid/view/View$OnClickListener;Landroid/view/View$OnLongClickListener;IIIZZLcom/tencent/mm/storage/FROM_SCENE;Ljava/util/List;Ljava/lang/String;Lcom/tencent/mm/plugin/sns/storage/SnsInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewF.setVisibility(((Integer) arrayList2.get(0)).intValue());
                    ie0.a.f(viewF, "com/tencent/mm/plugin/sns/ui/SnsMultiLineImageLineMgr", "setImages", "(Lcom/tencent/mm/plugin/sns/ui/PhotosContent;Lcom/tencent/mm/protocal/protobuf/TimeLineObject;Ljava/lang/String;Landroid/view/View$OnClickListener;Landroid/view/View$OnLongClickListener;IIIZZLcom/tencent/mm/storage/FROM_SCENE;Ljava/util/List;Ljava/lang/String;Lcom/tencent/mm/plugin/sns/storage/SnsInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
                tagImageViewG.setVisibility(8);
                com.tencent.mm.plugin.sns.model.l4.Na().Q(tagImageViewG);
                photosContent.g(i29).setPosition(i18);
                i29++;
                i28 = 0;
            }
            int i36 = i28;
            photosContent.g(i36).setVisibility(i36);
            View viewF2 = photosContent.f(i36);
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList3.add(Integer.valueOf(i36));
            Collections.reverse(arrayList3);
            ie0.a.d(viewF2, arrayList3.toArray(), "com/tencent/mm/plugin/sns/ui/SnsMultiLineImageLineMgr", "setImages", "(Lcom/tencent/mm/plugin/sns/ui/PhotosContent;Lcom/tencent/mm/protocal/protobuf/TimeLineObject;Ljava/lang/String;Landroid/view/View$OnClickListener;Landroid/view/View$OnLongClickListener;IIIZZLcom/tencent/mm/storage/FROM_SCENE;Ljava/util/List;Ljava/lang/String;Lcom/tencent/mm/plugin/sns/storage/SnsInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewF2.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(viewF2, "com/tencent/mm/plugin/sns/ui/SnsMultiLineImageLineMgr", "setImages", "(Lcom/tencent/mm/plugin/sns/ui/PhotosContent;Lcom/tencent/mm/protocal/protobuf/TimeLineObject;Ljava/lang/String;Landroid/view/View$OnClickListener;Landroid/view/View$OnLongClickListener;IIIZZLcom/tencent/mm/storage/FROM_SCENE;Ljava/util/List;Ljava/lang/String;Lcom/tencent/mm/plugin/sns/storage/SnsInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            if (list == null || list.size() <= 0) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsMultiLineImageLineMgr", "[%s][id:%s][media:%s] setSingle bitmap with with out size", "[image-flow]", snsInfo.getSnsId(), ((q84) linkedList2.get(0)).f408099d);
                e((q84) linkedList2.get(0), photosContent.g(0), str, i16, i18, z17, w6Var, i17, false, snsInfo, (MaskImageWithLivePhotoTagView) photosContent.f(0));
            } else {
                s84 s84Var = (s84) list.get(0);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsMultiLineImageLineMgr", "[%s][id:%s][media:%s] setSingle bitmap with size:[%d %d],", "[image-flow]", snsInfo.getSnsId(), ((q84) linkedList2.get(0)).f408099d, Float.valueOf(s84Var.f409681d), Float.valueOf(s84Var.f409682e));
                f((q84) linkedList2.get(0), photosContent.g(0), str, i16, i18, z17, w6Var, i17, false, s84Var, snsInfo, (MaskImageWithLivePhotoTagView) photosContent.f(0));
            }
            SnsMethodCalculate.markEndTimeMs("setImages", "com.tencent.mm.plugin.sns.ui.SnsMultiLineImageLineMgr");
            return;
        }
        com.tencent.mm.plugin.sns.model.k0 k0Var3 = !b() ? new com.tencent.mm.plugin.sns.model.k0(str2, size) : null;
        boolean z27 = this.f160596b;
        if (size != 4) {
            com.tencent.mm.plugin.sns.model.k0 k0Var4 = k0Var3;
            ArrayList arrayList4 = new ArrayList();
            SparseArray sparseArray3 = new SparseArray();
            SparseArray sparseArray4 = new SparseArray();
            int length = iArr.length - 1;
            while (length >= 0) {
                TagImageView tagImageViewG2 = photosContent.g(length);
                View viewF3 = photosContent.f(length);
                tagImageViewG2.setPosition(i18);
                if (length < linkedList2.size()) {
                    tagImageViewG2.setVisibility(0);
                    if (viewF3 != null) {
                        ArrayList arrayList5 = new ArrayList();
                        ThreadLocal threadLocal3 = je0.c.f279565a;
                        arrayList5.add(0);
                        Collections.reverse(arrayList5);
                        ie0.a.d(viewF3, arrayList5.toArray(), "com/tencent/mm/plugin/sns/ui/SnsMultiLineImageLineMgr", "setImages", "(Lcom/tencent/mm/plugin/sns/ui/PhotosContent;Lcom/tencent/mm/protocal/protobuf/TimeLineObject;Ljava/lang/String;Landroid/view/View$OnClickListener;Landroid/view/View$OnLongClickListener;IIIZZLcom/tencent/mm/storage/FROM_SCENE;Ljava/util/List;Ljava/lang/String;Lcom/tencent/mm/plugin/sns/storage/SnsInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        viewF3.setVisibility(((Integer) arrayList5.get(0)).intValue());
                        ie0.a.f(viewF3, "com/tencent/mm/plugin/sns/ui/SnsMultiLineImageLineMgr", "setImages", "(Lcom/tencent/mm/plugin/sns/ui/PhotosContent;Lcom/tencent/mm/protocal/protobuf/TimeLineObject;Ljava/lang/String;Landroid/view/View$OnClickListener;Landroid/view/View$OnLongClickListener;IIIZZLcom/tencent/mm/storage/FROM_SCENE;Ljava/util/List;Ljava/lang/String;Lcom/tencent/mm/plugin/sns/storage/SnsInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    }
                    arrayList4.add(tagImageViewG2);
                    qh qhVar3 = new qh();
                    qhVar3.f160373a = str;
                    qhVar3.f160374b = length;
                    qhVar3.f160376d = z17;
                    qhVar3.f160375c = i18;
                    tagImageViewG2.setTag(qhVar3);
                    if (z16 || !b()) {
                        q84 q84Var = (q84) linkedList2.get(qhVar3.f160374b);
                        com.tencent.mm.plugin.sns.model.k0 k0Var5 = k0Var4;
                        com.tencent.mm.plugin.sns.model.l4.Zb().k(q84Var.f408099d, k0Var5);
                        com.tencent.mm.plugin.sns.model.l4.Zb().j(q84Var.f408099d);
                        if (z16 && z27) {
                            k0Var = k0Var5;
                            if (!this.f160597c) {
                                qhVar = qhVar3;
                                tagImageView = tagImageViewG2;
                                com.tencent.mm.plugin.sns.model.l4.Na().Y(q84Var, tagImageViewG2, -1, i16, w6Var);
                                i19 = length;
                            }
                            qhVar2 = qhVar;
                        } else {
                            k0Var = k0Var5;
                        }
                        qhVar = qhVar3;
                        tagImageView = tagImageViewG2;
                        i19 = length;
                        g(str2, q84Var, tagImageView, i16, i18, w6Var);
                        qhVar2 = qhVar;
                    } else {
                        qhVar2 = qhVar3;
                        tagImageView = tagImageViewG2;
                        i19 = length;
                        k0Var = k0Var4;
                    }
                    sparseArray3.put(qhVar2.f160374b, (q84) linkedList2.get(qhVar2.f160374b));
                    sparseArray4.put(qhVar2.f160374b, tagImageView);
                } else {
                    i19 = length;
                    k0Var = k0Var4;
                    tagImageViewG2.setVisibility(8);
                    if (viewF3 != null) {
                        ArrayList arrayList6 = new ArrayList();
                        ThreadLocal threadLocal4 = je0.c.f279565a;
                        arrayList6.add(8);
                        Collections.reverse(arrayList6);
                        ie0.a.d(viewF3, arrayList6.toArray(), "com/tencent/mm/plugin/sns/ui/SnsMultiLineImageLineMgr", "setImages", "(Lcom/tencent/mm/plugin/sns/ui/PhotosContent;Lcom/tencent/mm/protocal/protobuf/TimeLineObject;Ljava/lang/String;Landroid/view/View$OnClickListener;Landroid/view/View$OnLongClickListener;IIIZZLcom/tencent/mm/storage/FROM_SCENE;Ljava/util/List;Ljava/lang/String;Lcom/tencent/mm/plugin/sns/storage/SnsInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        viewF3.setVisibility(((Integer) arrayList6.get(0)).intValue());
                        ie0.a.f(viewF3, "com/tencent/mm/plugin/sns/ui/SnsMultiLineImageLineMgr", "setImages", "(Lcom/tencent/mm/plugin/sns/ui/PhotosContent;Lcom/tencent/mm/protocal/protobuf/TimeLineObject;Ljava/lang/String;Landroid/view/View$OnClickListener;Landroid/view/View$OnLongClickListener;IIIZZLcom/tencent/mm/storage/FROM_SCENE;Ljava/util/List;Ljava/lang/String;Lcom/tencent/mm/plugin/sns/storage/SnsInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    }
                    com.tencent.mm.plugin.sns.model.l4.Na().Q(tagImageViewG2);
                }
                length = i19 - 1;
                k0Var4 = k0Var;
            }
            if (!z16 && b() && sparseArray3.size() > 0) {
                h(str2, sparseArray3, sparseArray4, i16, w6Var, size);
            }
            SnsMethodCalculate.markEndTimeMs("setImages", "com.tencent.mm.plugin.sns.ui.SnsMultiLineImageLineMgr");
            return;
        }
        ArrayList arrayList7 = new ArrayList();
        SparseArray sparseArray5 = new SparseArray();
        SparseArray sparseArray6 = new SparseArray();
        int length2 = iArr.length - 1;
        int i37 = 3;
        while (length2 >= 0) {
            TagImageView tagImageViewG3 = photosContent.g(length2);
            tagImageViewG3.setPosition(i18);
            View viewF4 = photosContent.f(length2);
            SparseArray sparseArray7 = sparseArray5;
            if (length2 == 0 || length2 == 1 || length2 == 3 || length2 == 4) {
                tagImageViewG3.setVisibility(0);
                if (viewF4 != null) {
                    ArrayList arrayList8 = new ArrayList();
                    ThreadLocal threadLocal5 = je0.c.f279565a;
                    i26 = length2;
                    arrayList8.add(0);
                    Collections.reverse(arrayList8);
                    ie0.a.d(viewF4, arrayList8.toArray(), "com/tencent/mm/plugin/sns/ui/SnsMultiLineImageLineMgr", "setImages", "(Lcom/tencent/mm/plugin/sns/ui/PhotosContent;Lcom/tencent/mm/protocal/protobuf/TimeLineObject;Ljava/lang/String;Landroid/view/View$OnClickListener;Landroid/view/View$OnLongClickListener;IIIZZLcom/tencent/mm/storage/FROM_SCENE;Ljava/util/List;Ljava/lang/String;Lcom/tencent/mm/plugin/sns/storage/SnsInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewF4.setVisibility(((Integer) arrayList8.get(0)).intValue());
                    ie0.a.f(viewF4, "com/tencent/mm/plugin/sns/ui/SnsMultiLineImageLineMgr", "setImages", "(Lcom/tencent/mm/plugin/sns/ui/PhotosContent;Lcom/tencent/mm/protocal/protobuf/TimeLineObject;Ljava/lang/String;Landroid/view/View$OnClickListener;Landroid/view/View$OnLongClickListener;IIIZZLcom/tencent/mm/storage/FROM_SCENE;Ljava/util/List;Ljava/lang/String;Lcom/tencent/mm/plugin/sns/storage/SnsInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                } else {
                    i26 = length2;
                }
                arrayList7.add(tagImageViewG3);
                qh qhVar4 = new qh();
                qhVar4.f160373a = str3;
                int i38 = i37;
                i37 = i38 - 1;
                qhVar4.f160374b = i38;
                qhVar4.f160376d = z26;
                qhVar4.f160375c = i18;
                tagImageViewG3.setTag(qhVar4);
                if (z16 || !b()) {
                    q84 q84Var2 = (q84) linkedList2.get(qhVar4.f160374b);
                    com.tencent.mm.plugin.sns.model.l4.Zb().k(q84Var2.f408099d, k0Var3);
                    com.tencent.mm.plugin.sns.model.l4.Zb().j(q84Var2.f408099d);
                    if (z16 && z27) {
                        com.tencent.mm.plugin.sns.model.l4.Na().Y(q84Var2, tagImageViewG3, -1, i16, w6Var);
                        sparseArray2 = sparseArray6;
                        sparseArray = sparseArray7;
                        z18 = z27;
                        tagImageView2 = tagImageViewG3;
                        k0Var2 = k0Var3;
                        arrayList = arrayList7;
                        i27 = i26;
                        z19 = true;
                        linkedList = linkedList2;
                        sparseArray.put(qhVar4.f160374b, (q84) linkedList.get(qhVar4.f160374b));
                        sparseArray2.put(qhVar4.f160374b, tagImageView2);
                    } else {
                        z18 = z27;
                        i27 = i26;
                        SparseArray sparseArray8 = sparseArray6;
                        tagImageView2 = tagImageViewG3;
                        z19 = true;
                        arrayList = arrayList7;
                        k0Var2 = k0Var3;
                        linkedList = linkedList2;
                        sparseArray = sparseArray7;
                        sparseArray2 = sparseArray8;
                        g(str2, q84Var2, tagImageView2, i16, i18, w6Var);
                        sparseArray.put(qhVar4.f160374b, (q84) linkedList.get(qhVar4.f160374b));
                        sparseArray2.put(qhVar4.f160374b, tagImageView2);
                    }
                } else {
                    sparseArray2 = sparseArray6;
                    sparseArray = sparseArray7;
                    z18 = z27;
                    tagImageView2 = tagImageViewG3;
                    k0Var2 = k0Var3;
                    arrayList = arrayList7;
                    i27 = i26;
                    z19 = true;
                    linkedList = linkedList2;
                    sparseArray.put(qhVar4.f160374b, (q84) linkedList.get(qhVar4.f160374b));
                    sparseArray2.put(qhVar4.f160374b, tagImageView2);
                }
            } else {
                tagImageViewG3.setVisibility(8);
                com.tencent.mm.plugin.sns.model.l4.Na().Q(tagImageViewG3);
                if (viewF4 != null) {
                    ArrayList arrayList9 = new ArrayList();
                    ThreadLocal threadLocal6 = je0.c.f279565a;
                    arrayList9.add(8);
                    Collections.reverse(arrayList9);
                    ie0.a.d(viewF4, arrayList9.toArray(), "com/tencent/mm/plugin/sns/ui/SnsMultiLineImageLineMgr", "setImages", "(Lcom/tencent/mm/plugin/sns/ui/PhotosContent;Lcom/tencent/mm/protocal/protobuf/TimeLineObject;Ljava/lang/String;Landroid/view/View$OnClickListener;Landroid/view/View$OnLongClickListener;IIIZZLcom/tencent/mm/storage/FROM_SCENE;Ljava/util/List;Ljava/lang/String;Lcom/tencent/mm/plugin/sns/storage/SnsInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewF4.setVisibility(((Integer) arrayList9.get(0)).intValue());
                    ie0.a.f(viewF4, "com/tencent/mm/plugin/sns/ui/SnsMultiLineImageLineMgr", "setImages", "(Lcom/tencent/mm/plugin/sns/ui/PhotosContent;Lcom/tencent/mm/protocal/protobuf/TimeLineObject;Ljava/lang/String;Landroid/view/View$OnClickListener;Landroid/view/View$OnLongClickListener;IIIZZLcom/tencent/mm/storage/FROM_SCENE;Ljava/util/List;Ljava/lang/String;Lcom/tencent/mm/plugin/sns/storage/SnsInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
                sparseArray2 = sparseArray6;
                sparseArray = sparseArray7;
                z18 = z27;
                i27 = length2;
                k0Var2 = k0Var3;
                arrayList = arrayList7;
                z19 = true;
                linkedList = linkedList2;
            }
            length2 = i27 - 1;
            sparseArray6 = sparseArray2;
            sparseArray5 = sparseArray;
            linkedList2 = linkedList;
            z27 = z18;
            k0Var3 = k0Var2;
            str3 = str;
            z26 = z17;
            arrayList7 = arrayList;
        }
        SparseArray sparseArray9 = sparseArray6;
        SparseArray sparseArray10 = sparseArray5;
        if (!z16 && b() && sparseArray10.size() > 0) {
            h(str2, sparseArray10, sparseArray9, i16, w6Var, size);
        }
        SnsMethodCalculate.markEndTimeMs("setImages", "com.tencent.mm.plugin.sns.ui.SnsMultiLineImageLineMgr");
    }

    public final boolean e(q84 q84Var, QFadeImageView qFadeImageView, String str, int i16, int i17, boolean z16, com.tencent.mm.storage.w6 w6Var, int i18, boolean z17, SnsInfo snsInfo, View view) {
        SnsMethodCalculate.markStartTimeMs("setSingle", "com.tencent.mm.plugin.sns.ui.SnsMultiLineImageLineMgr");
        boolean zF = f(q84Var, qFadeImageView, str, i16, i17, z16, w6Var, i18, z17, new s84(), snsInfo, view);
        SnsMethodCalculate.markEndTimeMs("setSingle", "com.tencent.mm.plugin.sns.ui.SnsMultiLineImageLineMgr");
        return zF;
    }

    public final boolean f(q84 q84Var, QFadeImageView qFadeImageView, String str, int i16, int i17, boolean z16, com.tencent.mm.storage.w6 w6Var, int i18, boolean z17, s84 s84Var, SnsInfo snsInfo, View view) {
        String str2;
        boolean z18;
        String str3;
        boolean zK0;
        double d16;
        double d17;
        String str4;
        String str5;
        String str6;
        boolean z19;
        String str7;
        SnsMethodCalculate.markStartTimeMs("setSingle", "com.tencent.mm.plugin.sns.ui.SnsMultiLineImageLineMgr");
        if (qFadeImageView == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SnsMultiLineImageLineMgr", "", null);
            SnsMethodCalculate.markEndTimeMs("setSingle", "com.tencent.mm.plugin.sns.ui.SnsMultiLineImageLineMgr");
            return false;
        }
        qh qhVar = new qh();
        qhVar.f160373a = str;
        qhVar.f160374b = 0;
        new ArrayList().add(qFadeImageView);
        qhVar.f160376d = z16;
        qhVar.f160375c = i17;
        qFadeImageView.setTag(qhVar);
        String strT0 = pw3.x0.t0(snsInfo.field_snsId);
        if (i18 == 10 && z17) {
            com.tencent.mm.plugin.sns.model.i1 i1VarNa = com.tencent.mm.plugin.sns.model.l4.Na();
            i1VarNa.getClass();
            SnsMethodCalculate.markStartTimeMs("setSnsBlurThumb", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
            SnsMethodCalculate.markStartTimeMs("setSnsBlurThumb", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
            if (q84Var == null || (str7 = q84Var.f408099d) == null || str7.equals("")) {
                str2 = "setSingle";
                str5 = "com.tencent.mm.plugin.sns.model.LazyerImageLoader2";
                str6 = "setSnsBlurThumb";
                z19 = false;
                SnsMethodCalculate.markEndTimeMs(str6, str5);
            } else {
                String strY = pw3.x0.y(4, q84Var.f408099d);
                str6 = "setSnsBlurThumb";
                str2 = "setSingle";
                str5 = "com.tencent.mm.plugin.sns.model.LazyerImageLoader2";
                i1VarNa.N(strT0, q84Var, strY, w6Var, false);
                i1VarNa.u0(qFadeImageView, strY, true, -1, i16);
                com.tencent.mm.memory.r rVarK = i1VarNa.k(strY, q84Var.f408099d);
                if (pw3.x0.g(rVarK)) {
                    z19 = false;
                    i1VarNa.S(qFadeImageView, strY, rVarK, false);
                    gx3.r0.m(q84Var.f408099d);
                    gx3.r0.o(q84Var.f408099d);
                    SnsMethodCalculate.markEndTimeMs(str6, str5);
                } else {
                    i1VarNa.s0(qFadeImageView);
                    if (((HashSet) i1VarNa.f154506x).contains(strY)) {
                        SnsMethodCalculate.markEndTimeMs(str6, str5);
                    } else {
                        i1VarNa.J(4, q84Var, w6Var, strT0);
                        SnsMethodCalculate.markEndTimeMs(str6, str5);
                    }
                    z19 = false;
                }
            }
            SnsMethodCalculate.markEndTimeMs(str6, str5);
            z18 = z19;
            zK0 = true;
        } else {
            str2 = "setSingle";
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsMultiLineImageLineMgr", "[%s][id:%s][media:%s] setSnsThumb start", "[image-flow]", strT0, q84Var.f408099d);
            if (snsInfo.isAd() && this.f160596b) {
                z18 = false;
                zK0 = com.tencent.mm.plugin.sns.model.l4.Na().Y(q84Var, qFadeImageView, -1, i16, w6Var);
                str3 = strT0;
            } else {
                z18 = false;
                com.tencent.mm.plugin.sns.model.i1 i1VarNa2 = com.tencent.mm.plugin.sns.model.l4.Na();
                i1VarNa2.getClass();
                SnsMethodCalculate.markStartTimeMs("setSnsThumb", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
                str3 = strT0;
                zK0 = i1VarNa2.k0(q84Var, qFadeImageView, -1, i16, w6Var, 1, str3);
                SnsMethodCalculate.markEndTimeMs("setSnsThumb", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsMultiLineImageLineMgr", "[%s][id:%s][media:%s] setSnsThumb finish with result:%b", "[image-flow]", str3, q84Var.f408099d, Boolean.valueOf(zK0));
        }
        s84 s84Var2 = q84Var.f408109p;
        if (s84Var2 != null) {
            d17 = s84Var2.f409681d;
            d16 = s84Var2.f409682e;
        } else {
            d16 = 0.0d;
            d17 = 0.0d;
        }
        Pair pairA = a(s84Var, d17, d16, this.f160595a, snsInfo, i18 != 2 ? z18 : true);
        double dDoubleValue = ((Double) pairA.first).doubleValue();
        double dDoubleValue2 = ((Double) pairA.second).doubleValue();
        if (view.getLayoutParams() instanceof FrameLayout.LayoutParams) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) qFadeImageView.getLayoutParams();
            if (layoutParams.width == dDoubleValue && layoutParams.height == dDoubleValue2) {
                SnsMethodCalculate.markEndTimeMs(str2, "com.tencent.mm.plugin.sns.ui.SnsMultiLineImageLineMgr");
                return zK0;
            }
            str4 = str2;
            view.setLayoutParams(new FrameLayout.LayoutParams((int) dDoubleValue, (int) dDoubleValue2));
        } else {
            str4 = str2;
        }
        SnsMethodCalculate.markEndTimeMs(str4, "com.tencent.mm.plugin.sns.ui.SnsMultiLineImageLineMgr");
        return zK0;
    }

    public final void g(String str, q84 q84Var, QFadeImageView qFadeImageView, int i16, int i17, com.tencent.mm.storage.w6 w6Var) throws Resources.NotFoundException {
        SnsMethodCalculate.markStartTimeMs("setSnsGrid", "com.tencent.mm.plugin.sns.ui.SnsMultiLineImageLineMgr");
        com.tencent.mm.plugin.sns.model.l4.Na().b0(str, q84Var, qFadeImageView, i16, w6Var);
        SnsMethodCalculate.markEndTimeMs("setSnsGrid", "com.tencent.mm.plugin.sns.ui.SnsMultiLineImageLineMgr");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r9v6 */
    public void h(String str, SparseArray sparseArray, SparseArray sparseArray2, int i16, com.tencent.mm.storage.w6 w6Var, int i17) throws Resources.NotFoundException {
        SparseArray sparseArray3;
        boolean z16;
        SnsMethodCalculate.markStartTimeMs("setSnsMultiImg", "com.tencent.mm.plugin.sns.ui.SnsMultiLineImageLineMgr");
        com.tencent.mm.plugin.sns.model.i1 i1VarNa = com.tencent.mm.plugin.sns.model.l4.Na();
        i1VarNa.getClass();
        SnsMethodCalculate.markStartTimeMs("setSnsMultiImg", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LazyerImageLoader2", "enter group img download logic!", null);
        if (sparseArray == null || sparseArray.size() <= 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LazyerImageLoader2", "setSnsMultiImg check params, medias is invalid.", null);
            SnsMethodCalculate.markEndTimeMs("setSnsMultiImg", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
        } else if (sparseArray2 == null || sparseArray2.size() <= 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LazyerImageLoader2", "setSnsMultiImg check params, imageViews is invalid.", null);
            SnsMethodCalculate.markEndTimeMs("setSnsMultiImg", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
        } else {
            int size = sparseArray.size();
            int size2 = sparseArray2.size();
            int i18 = size == size2 ? size : -1;
            if (-1 == i18) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LazyerImageLoader2", "setSnsMultiImg check params, mediaSize(%d) != imgViewSize(%d).", Integer.valueOf(size), Integer.valueOf(size2));
                SnsMethodCalculate.markEndTimeMs("setSnsMultiImg", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
            } else {
                SparseArray sparseArray4 = new SparseArray();
                SparseArray sparseArray5 = new SparseArray();
                SparseArray sparseArray6 = new SparseArray();
                ?? r96 = 0;
                int i19 = 0;
                while (i19 < i18) {
                    int iKeyAt = sparseArray.keyAt(i19);
                    q84 q84Var = (q84) sparseArray.get(iKeyAt);
                    View view = (View) sparseArray2.get(iKeyAt);
                    view.setDrawingCacheEnabled(r96);
                    String strY = pw3.x0.y(r96, q84Var.f408099d);
                    int i26 = i19;
                    i1VarNa.N(str, q84Var, strY, w6Var, true);
                    SparseArray sparseArray7 = sparseArray4;
                    i1VarNa.x0(view, strY, true, -1, i16, com.tencent.mm.plugin.sns.model.z1.IMG_SCENE_NONE);
                    com.tencent.mm.memory.r rVarK = i1VarNa.k(strY, q84Var.f408099d);
                    if (pw3.x0.g(rVarK)) {
                        sparseArray3 = sparseArray7;
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LazyerImageLoader2", "setSnsMultiImg, cache hit.", null);
                        gx3.r0.m(q84Var.f408099d);
                        gx3.r0.o(q84Var.f408099d);
                        z16 = false;
                        i1VarNa.S(view, strY, rVarK, false);
                        if (!com.tencent.mm.plugin.sns.model.l4.Na().A(q84Var) && fz3.d.f234378a.h()) {
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LazyerImageLoader2", "[%s][id:%s][media:%s] local file not exist,re download", "[image-flow]", str, q84Var.f408099d);
                            sparseArray3.put(iKeyAt, q84Var);
                        }
                    } else {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LazyerImageLoader2", "setSnsMultiImg, cache miss.", null);
                        i1VarNa.s0(view);
                        if (((HashSet) i1VarNa.f154506x).contains(strY)) {
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LazyerImageLoader2", "%s in hashSet ignore", strY);
                            sparseArray3 = sparseArray7;
                        } else {
                            sparseArray3 = sparseArray7;
                            sparseArray3.put(iKeyAt, q84Var);
                        }
                        z16 = false;
                    }
                    r96 = z16;
                    sparseArray4 = sparseArray3;
                    i19 = i26 + 1;
                }
                SparseArray sparseArray8 = sparseArray4;
                if (sparseArray8.size() != 0) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LazyerImageLoader2", "ok, let's download.", null);
                    com.tencent.mm.plugin.sns.model.l4.rd().execute(new com.tencent.mm.plugin.sns.model.s1(i1VarNa, sparseArray8, sparseArray5, sparseArray6, str, w6Var, i17));
                }
                SnsMethodCalculate.markEndTimeMs("setSnsMultiImg", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
            }
        }
        SnsMethodCalculate.markEndTimeMs("setSnsMultiImg", "com.tencent.mm.plugin.sns.ui.SnsMultiLineImageLineMgr");
    }
}
