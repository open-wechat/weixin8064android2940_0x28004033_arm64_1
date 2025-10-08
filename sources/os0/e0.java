package os0;

import com.tencent.maas.model.MJTemplateCategory;
import com.tencent.maas.model.MJTemplateInfo;
import com.tencent.maas.model.MJTemplateRecommendResult;
import com.tencent.mm.mj_template.maas.uic.MaasSdkUIC;
import com.tencent.mm.repairer.config.mjpublisher.RepairerConfigAlbumQuickCreationDisplayTemplateNumber;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class e0 implements g {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f321843a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f321844b;

    /* renamed from: c, reason: collision with root package name */
    public final List f321845c;

    /* renamed from: d, reason: collision with root package name */
    public final List f321846d;

    /* renamed from: e, reason: collision with root package name */
    public String f321847e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f321848f;

    /* renamed from: g, reason: collision with root package name */
    public final oh5.g f321849g;

    /* renamed from: h, reason: collision with root package name */
    public final Map f321850h;

    /* renamed from: i, reason: collision with root package name */
    public oh5.l f321851i;

    /* renamed from: j, reason: collision with root package name */
    public Continuation f321852j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ MaasSdkUIC f321853k;

    /* JADX WARN: Removed duplicated region for block: B:9:0x002e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public e0(com.tencent.mm.mj_template.maas.uic.MaasSdkUIC r6) {
        /*
            r5 = this;
            r5.f321853k = r6
            r5.<init>()
            v55.c1 r6 = v55.c1.f378898a
            com.tencent.mm.repairer.config.mjtemplate.RepairerConfigSnsMoreTemplateEntrance r0 = new com.tencent.mm.repairer.config.mjtemplate.RepairerConfigSnsMoreTemplateEntrance
            r0.<init>()
            int r6 = r6.g(r0)
            java.lang.Class<iw1.e0> r0 = iw1.e0.class
            r1 = 0
            r2 = 2
            r3 = 1
            if (r6 == r2) goto L2f
            r2 = 3
            if (r6 == r2) goto L2e
            bv4.m r6 = bv4.n0.c(r0)
            iw1.e0 r6 = (iw1.e0) r6
            com.tencent.mm.repairer.config.mjtemplate.RepairerConfigSnsMoreTemplateEntrance r2 = new com.tencent.mm.repairer.config.mjtemplate.RepairerConfigSnsMoreTemplateEntrance
            r2.<init>()
            oy1.e r6 = (oy1.e) r6
            int r6 = r6.Ta(r2)
            if (r6 != r3) goto L2e
            goto L2f
        L2e:
            r3 = r1
        L2f:
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r2 = "enableShowMoreTemplateEntrance: "
            r6.<init>(r2)
            r6.append(r3)
            java.lang.String r6 = r6.toString()
            java.lang.String r2 = "SnsMaasConfigImpl"
            r4 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r2, r6, r4)
            r5.f321843a = r3
            bv4.m r6 = bv4.n0.c(r0)
            iw1.e0 r6 = (iw1.e0) r6
            iw1.c0 r0 = iw1.c0.clicfg_sns_maas_ai_template_force_skip
            oy1.e r6 = (oy1.e) r6
            boolean r6 = r6.Na(r0, r1)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "forceSkipAITemplateRecommend: "
            r0.<init>(r1)
            r0.append(r6)
            java.lang.String r0 = r0.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r2, r0, r4)
            r5.f321844b = r6
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            r5.f321845c = r6
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            r5.f321846d = r6
            os0.z r6 = os0.z.f322101d
            oh5.g r6 = oh5.h.a(r6)
            r5.f321849g = r6
            java.util.LinkedHashMap r6 = new java.util.LinkedHashMap
            r6.<init>()
            r5.f321850h = r6
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: os0.e0.<init>(com.tencent.mm.mj_template.maas.uic.MaasSdkUIC):void");
    }

    public final void b(MJTemplateRecommendResult recommendResult) {
        List arrayList;
        kotlin.jvm.internal.o.g(recommendResult, "recommendResult");
        com.tencent.mm.sdk.platformtools.m2.j("MaasMultiTemplate.MaasSdkUIC", "pushData: ", null);
        List<MJTemplateCategory> categories = recommendResult.getCategories();
        if (categories != null) {
            arrayList = new ArrayList();
            Iterator<T> it = categories.iterator();
            while (it.hasNext()) {
                List<MJTemplateInfo> templateInfos = ((MJTemplateCategory) it.next()).getTemplateInfos();
                kotlin.jvm.internal.o.f(templateInfos, "getTemplateInfos(...)");
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : templateInfos) {
                    String aIModelType = ((MJTemplateInfo) obj).getAIModelType();
                    if ((((aIModelType == null || aIModelType.length() == 0) ^ true) && this.f321844b) ? false : true) {
                        arrayList2.add(obj);
                    }
                }
                ph5.h0.u(arrayList, arrayList2);
            }
        } else {
            arrayList = ph5.p0.f327427d;
        }
        List list = this.f321845c;
        ArrayList arrayList3 = new ArrayList(ph5.d0.q(list, 10));
        Iterator it5 = list.iterator();
        while (it5.hasNext()) {
            arrayList3.add(((MJTemplateInfo) it5.next()).getTemplateID());
        }
        List list2 = this.f321846d;
        ArrayList arrayList4 = new ArrayList(ph5.d0.q(list2, 10));
        Iterator it6 = list2.iterator();
        while (it6.hasNext()) {
            arrayList4.add(((MJTemplateInfo) it6.next()).getTemplateID());
        }
        List listR0 = ph5.n0.r0(arrayList3, arrayList4);
        ArrayList arrayList5 = new ArrayList();
        for (Object obj2 : arrayList) {
            if (!((ArrayList) listR0).contains(((MJTemplateInfo) obj2).getTemplateID())) {
                arrayList5.add(obj2);
            }
        }
        this.f321848f = recommendResult.isEnableSingleTemplateMusicRec();
        arrayList5.toString();
        com.tencent.mm.sdk.platformtools.m2.j("MaasMultiTemplate.MaasSdkUIC", "pushData: get " + arrayList.size() + " data, filtered " + arrayList5.size() + ", hasNext " + recommendResult.isHasMoreTemplates() + ", isEnableSingleTemplateMusicRec " + this.f321848f, null);
        int iTa = this.f321843a ? kotlin.jvm.internal.o.b(this.f321853k.f65678e.f321880a, "MomentsTemplateRecommendv2") ? 3 : ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Ta(new RepairerConfigAlbumQuickCreationDisplayTemplateNumber()) : Integer.MAX_VALUE;
        if (((ArrayList) this.f321846d).size() < iTa) {
            ((ArrayList) this.f321846d).addAll(ph5.n0.I0(arrayList5, iTa));
            if (arrayList5.size() > iTa) {
                synchronized (this.f321853k.f65690t) {
                    ((ArrayList) this.f321845c).addAll(ph5.n0.J0(arrayList5, arrayList5.size() - iTa));
                }
            }
            Continuation continuation = this.f321852j;
            if (continuation != null) {
                Result.Companion companion = Result.INSTANCE;
                continuation.resumeWith(Result.m311constructorimpl(new oh5.l(Boolean.valueOf(recommendResult.isHasMoreTemplates()), this.f321845c)));
            }
            this.f321852j = null;
        } else {
            synchronized (this.f321853k.f65690t) {
                ((ArrayList) this.f321845c).addAll(arrayList5);
            }
        }
        this.f321847e = recommendResult.isHasMoreTemplates() ? recommendResult.getPagingContext() : null;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x006b A[PHI: r2 r9 r10
  0x006b: PHI (r2v12 os0.e0) = (r2v7 os0.e0), (r2v13 os0.e0) binds: [B:14:0x003d, B:23:0x008e] A[DONT_GENERATE, DONT_INLINE]
  0x006b: PHI (r9v5 int) = (r9v0 int), (r9v6 int) binds: [B:14:0x003d, B:23:0x008e] A[DONT_GENERATE, DONT_INLINE]
  0x006b: PHI (r10v6 int) = (r10v0 int), (r10v7 int) binds: [B:14:0x003d, B:23:0x008e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0089 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x0087 -> B:22:0x008a). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object c(int r9, int r10, kotlin.coroutines.Continuation r11) {
        /*
            r8 = this;
            boolean r0 = r11 instanceof os0.b0
            if (r0 == 0) goto L13
            r0 = r11
            os0.b0 r0 = (os0.b0) r0
            int r1 = r0.f321804i
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f321804i = r1
            goto L18
        L13:
            os0.b0 r0 = new os0.b0
            r0.<init>(r8, r11)
        L18:
            java.lang.Object r11 = r0.f321802g
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f321804i
            r3 = 0
            java.lang.String r4 = "MaasMultiTemplate.MaasSdkUIC"
            r5 = 1
            if (r2 == 0) goto L3d
            if (r2 != r5) goto L35
            int r9 = r0.f321801f
            int r10 = r0.f321800e
            java.lang.Object r2 = r0.f321799d
            os0.e0 r2 = (os0.e0) r2
            kotlin.ResultKt.throwOnFailure(r11)
            r7 = r10
            r10 = r9
            r9 = r7
            goto L8a
        L35:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L3d:
            kotlin.ResultKt.throwOnFailure(r11)
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            java.lang.String r2 = "requestData: listSize "
            r11.<init>(r2)
            java.util.List r2 = r8.f321845c
            java.util.ArrayList r2 = (java.util.ArrayList) r2
            int r2 = r2.size()
            r11.append(r2)
            java.lang.String r2 = " offset "
            r11.append(r2)
            r11.append(r9)
            java.lang.String r2 = " pageSize "
            r11.append(r2)
            r11.append(r10)
            java.lang.String r11 = r11.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r4, r11, r3)
            r2 = r8
        L6b:
            java.util.List r11 = r2.f321845c
            java.util.ArrayList r11 = (java.util.ArrayList) r11
            int r11 = r11.size()
            int r6 = r9 + r10
            if (r11 >= r6) goto Laa
            java.lang.String r11 = r2.f321847e
            if (r11 == 0) goto Laa
            r0.f321799d = r2
            r0.f321800e = r9
            r0.f321801f = r10
            r0.f321804i = r5
            java.lang.Object r11 = r2.d(r0)
            if (r11 != r1) goto L8a
            return r1
        L8a:
            java.lang.Throwable r11 = (java.lang.Throwable) r11
            boolean r11 = r11 instanceof java.util.concurrent.CancellationException
            if (r11 == 0) goto L6b
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            java.lang.String r0 = "requestData: cancel, "
            r11.<init>(r0)
            java.util.List r0 = r2.f321845c
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            int r0 = r0.size()
            r11.append(r0)
            java.lang.String r11 = r11.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r4, r11, r3)
        Laa:
            oh5.l r11 = new oh5.l
            java.lang.String r0 = r2.f321847e
            if (r0 == 0) goto Lb1
            goto Lb2
        Lb1:
            r5 = 0
        Lb2:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r5)
            java.util.List r1 = r2.f321845c
            r2 = r1
            java.util.ArrayList r2 = (java.util.ArrayList) r2
            int r2 = r2.size()
            int r10 = r10 + r9
            if (r2 >= r10) goto Ld0
            r10 = r1
            java.util.ArrayList r10 = (java.util.ArrayList) r10
            int r10 = r10.size()
            java.util.ArrayList r1 = (java.util.ArrayList) r1
            java.util.List r9 = r1.subList(r9, r10)
            goto Ld6
        Ld0:
            java.util.ArrayList r1 = (java.util.ArrayList) r1
            java.util.List r9 = r1.subList(r9, r10)
        Ld6:
            r11.<init>(r0, r9)
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: os0.e0.c(int, int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0085 A[Catch: all -> 0x0030, TryCatch #0 {all -> 0x0030, blocks: (B:12:0x002c, B:32:0x0079, B:34:0x007d, B:37:0x0085, B:38:0x008a, B:23:0x005f, B:25:0x0065, B:28:0x006b), top: B:46:0x0024 }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00a9 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object d(kotlin.coroutines.Continuation r9) {
        /*
            r8 = this;
            boolean r0 = r9 instanceof os0.d0
            if (r0 == 0) goto L13
            r0 = r9
            os0.d0 r0 = (os0.d0) r0
            int r1 = r0.f321830g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f321830g = r1
            goto L18
        L13:
            os0.d0 r0 = new os0.d0
            r0.<init>(r8, r9)
        L18:
            java.lang.Object r9 = r0.f321828e
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f321830g
            oh5.f0 r3 = oh5.f0.f319900a
            r4 = 1
            java.lang.String r5 = "MaasMultiTemplate.MaasSdkUIC"
            r6 = 0
            if (r2 == 0) goto L3a
            if (r2 != r4) goto L32
            java.lang.Object r0 = r0.f321827d
            os0.e0 r0 = (os0.e0) r0
            kotlin.ResultKt.throwOnFailure(r9)     // Catch: java.lang.Throwable -> L30
            goto L79
        L30:
            r9 = move-exception
            goto L8f
        L32:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L3a:
            kotlin.ResultKt.throwOnFailure(r9)
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            java.lang.String r2 = "dataHolder triggerRecommend: "
            r9.<init>(r2)
            java.lang.String r2 = r8.f321847e
            if (r2 == 0) goto L52
            int r2 = r2.length()
            java.lang.Integer r7 = new java.lang.Integer
            r7.<init>(r2)
            goto L53
        L52:
            r7 = r6
        L53:
            r9.append(r7)
            java.lang.String r9 = r9.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r5, r9, r6)
            com.tencent.mm.mj_template.maas.uic.MaasSdkUIC r9 = r8.f321853k
            kotlin.Result$Companion r2 = kotlin.Result.INSTANCE     // Catch: java.lang.Throwable -> L30
            ls0.l7 r2 = r9.f65677d     // Catch: java.lang.Throwable -> L30
            if (r2 == 0) goto L82
            java.lang.String r7 = r8.f321847e     // Catch: java.lang.Throwable -> L30
            if (r7 != 0) goto L6b
            java.lang.String r7 = ""
        L6b:
            java.lang.String r9 = r9.f65684n     // Catch: java.lang.Throwable -> L30
            r0.f321827d = r8     // Catch: java.lang.Throwable -> L30
            r0.f321830g = r4     // Catch: java.lang.Throwable -> L30
            java.lang.Object r9 = r2.j(r7, r9, r0)     // Catch: java.lang.Throwable -> L30
            if (r9 != r1) goto L78
            return r1
        L78:
            r0 = r8
        L79:
            com.tencent.maas.model.MJTemplateRecommendResult r9 = (com.tencent.maas.model.MJTemplateRecommendResult) r9     // Catch: java.lang.Throwable -> L30
            if (r9 == 0) goto L82
            r0.b(r9)     // Catch: java.lang.Throwable -> L30
            r9 = r3
            goto L83
        L82:
            r9 = r6
        L83:
            if (r9 != 0) goto L8a
            java.lang.String r9 = "dataHolder triggerRecommend: recommend error"
            com.tencent.mm.sdk.platformtools.m2.e(r5, r9, r6)     // Catch: java.lang.Throwable -> L30
        L8a:
            java.lang.Object r9 = kotlin.Result.m311constructorimpl(r3)     // Catch: java.lang.Throwable -> L30
            goto L99
        L8f:
            kotlin.Result$Companion r0 = kotlin.Result.INSTANCE
            java.lang.Object r9 = kotlin.ResultKt.createFailure(r9)
            java.lang.Object r9 = kotlin.Result.m311constructorimpl(r9)
        L99:
            java.lang.Throwable r9 = kotlin.Result.m314exceptionOrNullimpl(r9)
            if (r9 == 0) goto La9
            r0 = 0
            java.lang.Object[] r0 = new java.lang.Object[r0]
            java.lang.String r1 = "triggerRecommend: onFailure"
            com.tencent.mm.sdk.platformtools.m2.n(r5, r9, r1, r0)
            return r9
        La9:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: os0.e0.d(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
