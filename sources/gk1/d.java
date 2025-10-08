package gk1;

import android.content.Context;
import com.tencent.pigeon.biz.PersonalCenterJumpInfo;

/* loaded from: classes8.dex */
public final class d extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ PersonalCenterJumpInfo f247854d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f247855e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(PersonalCenterJumpInfo personalCenterJumpInfo, Context context) {
        super(1);
        this.f247854d = personalCenterJumpInfo;
        this.f247855e = context;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x001a  */
    @Override // di5.l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object invoke(java.lang.Object r20) {
        /*
            r19 = this;
            r0 = r19
            r1 = r20
            com.tencent.pigeon.biz.BizImageSelectInfo r1 = (com.tencent.pigeon.biz.BizImageSelectInfo) r1
            java.lang.String r2 = "imageInfo"
            kotlin.jvm.internal.o.g(r1, r2)
            java.util.List r2 = r1.getImgList()
            if (r2 == 0) goto L1a
            boolean r2 = r2.isEmpty()
            r3 = 1
            r2 = r2 ^ r3
            if (r2 != r3) goto L1a
            goto L1b
        L1a:
            r3 = 0
        L1b:
            r2 = 0
            if (r3 != 0) goto L28
            java.lang.String r1 = "MicroMsg.BizFlutterPersonalCenterMgr"
            java.lang.String r3 = "select photo with empty result"
            com.tencent.mm.sdk.platformtools.m2.s(r1, r3, r2)
            goto Lce
        L28:
            java.util.ArrayList r9 = new java.util.ArrayList
            r9.<init>()
            java.util.List r3 = r1.getImgList()
            if (r3 == 0) goto L99
            java.util.Iterator r3 = r3.iterator()
        L37:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L99
            java.lang.Object r4 = r3.next()
            com.tencent.pigeon.biz.BizSelectPhotoInfo r4 = (com.tencent.pigeon.biz.BizSelectPhotoInfo) r4
            if (r4 == 0) goto L37
            com.tencent.pigeon.biz.PersonalCenterJumpPhotoInfo r5 = new com.tencent.pigeon.biz.PersonalCenterJumpPhotoInfo
            java.lang.String r11 = r4.getPath()
            java.lang.String r12 = r4.getMimeType()
            java.lang.Long r13 = r4.getWidth()
            java.lang.Long r14 = r4.getHeight()
            com.tencent.pigeon.biz.BizPhotoExtInfo r6 = r4.getPhotoExtInfo()
            if (r6 == 0) goto L63
            java.lang.Boolean r6 = r6.isLivePhoto()
            r15 = r6
            goto L64
        L63:
            r15 = r2
        L64:
            com.tencent.pigeon.biz.BizPhotoExtInfo r6 = r4.getPhotoExtInfo()
            if (r6 == 0) goto L71
            java.lang.String r6 = r6.getLivePhotoVideoPath()
            r16 = r6
            goto L73
        L71:
            r16 = r2
        L73:
            com.tencent.pigeon.biz.BizPhotoExtInfo r6 = r4.getPhotoExtInfo()
            if (r6 == 0) goto L80
            java.lang.Double r6 = r6.getLatitude()
            r17 = r6
            goto L82
        L80:
            r17 = r2
        L82:
            com.tencent.pigeon.biz.BizPhotoExtInfo r4 = r4.getPhotoExtInfo()
            if (r4 == 0) goto L8f
            java.lang.Double r4 = r4.getLongitude()
            r18 = r4
            goto L91
        L8f:
            r18 = r2
        L91:
            r10 = r5
            r10.<init>(r11, r12, r13, r14, r15, r16, r17, r18)
            r9.add(r5)
            goto L37
        L99:
            com.tencent.pigeon.biz.PersonalCenterJumpInfo$Companion r3 = com.tencent.pigeon.biz.PersonalCenterJumpInfo.INSTANCE
            com.tencent.pigeon.biz.PersonalCenterJumpInfo r4 = r0.f247854d
            java.lang.String r5 = r4.getAppId()
            java.lang.String r6 = r4.getEnterPath()
            java.lang.Long r7 = r4.getScene()
            java.lang.String r8 = r4.getSceneNote()
            java.lang.Boolean r10 = java.lang.Boolean.FALSE
            java.lang.Long r1 = r1.getPicFromScene()
            java.lang.String r11 = ""
            r4 = r5
            r5 = r6
            r6 = r7
            r7 = r8
            r8 = r10
            r10 = r1
            java.lang.Object[] r1 = new java.lang.Object[]{r4, r5, r6, r7, r8, r9, r10, r11}
            java.util.List r1 = ph5.c0.k(r1)
            com.tencent.pigeon.biz.PersonalCenterJumpInfo r1 = r3.fromList(r1)
            bu0.v0 r3 = bu0.v0.f17957a
            android.content.Context r4 = r0.f247855e
            r3.d(r4, r1, r2)
        Lce:
            oh5.f0 r1 = oh5.f0.f319900a
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: gk1.d.invoke(java.lang.Object):java.lang.Object");
    }
}
