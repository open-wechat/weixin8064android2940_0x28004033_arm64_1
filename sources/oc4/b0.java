package oc4;

import android.app.Activity;
import android.content.Intent;
import com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider;
import com.tencent.mm.plugin.vlog.ui.video.VideoCompositionRemuxUI;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;

@cv4.b
/* loaded from: classes10.dex */
public final class b0 extends bv4.w implements k80.f {

    /* renamed from: d, reason: collision with root package name */
    public final String f317869d = "MicroMsg.VideoJumperApiImpl";

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object aa(java.lang.String r7, java.lang.String r8, java.lang.String r9, kotlin.coroutines.Continuation r10) {
        /*
            r6 = this;
            boolean r0 = r10 instanceof oc4.z
            if (r0 == 0) goto L13
            r0 = r10
            oc4.z r0 = (oc4.z) r0
            int r1 = r0.f317926g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f317926g = r1
            goto L18
        L13:
            oc4.z r0 = new oc4.z
            r0.<init>(r6, r10)
        L18:
            java.lang.Object r10 = r0.f317924e
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f317926g
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L34
            if (r2 != r4) goto L2c
            java.lang.Object r7 = r0.f317923d
            oc4.b0 r7 = (oc4.b0) r7
            kotlin.ResultKt.throwOnFailure(r10)
            goto L90
        L2c:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L34:
            kotlin.ResultKt.throwOnFailure(r10)
            com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider r7 = com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider.c(r7, r8, r9)
            r7.F = r4
            r8 = 0
            r7.f146474z = r8
            java.lang.Class<hb0.m0> r9 = hb0.m0.class
            bv4.m r9 = bv4.n0.c(r9)
            hb0.m0 r9 = (hb0.m0) r9
            gb0.z0 r9 = (gb0.z0) r9
            com.tencent.mm.modelcontrol.VideoTransPara r9 = r9.ma()
            r7.f146462n = r9
            android.os.Bundle r9 = r7.M
            java.lang.String r10 = "KEY_TEC_REPORTRemuxHevcEncode_SCENE"
            r2 = 2
            r9.putInt(r10, r2)
            ei3.n r10 = ei3.n.f221646a
            boolean r2 = r10.c(r8)
            java.lang.String r5 = "key_use_hevc_hard"
            r9.putBoolean(r5, r2)
            boolean r10 = r10.c(r4)
            java.lang.String r2 = "key_use_hevc_soft"
            r9.putBoolean(r2, r10)
            java.lang.String r10 = "key_use_aba_change_resolution"
            r9.putBoolean(r10, r8)
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r9 = "RemuxChain provider >> "
            r8.<init>(r9)
            r8.append(r7)
            java.lang.String r8 = r8.toString()
            java.lang.String r9 = r6.f317869d
            com.tencent.mm.sdk.platformtools.m2.j(r9, r8, r3)
            r0.f317923d = r6
            r0.f317926g = r4
            java.lang.Object r10 = r6.fa(r7, r0)
            if (r10 != r1) goto L8f
            return r1
        L8f:
            r7 = r6
        L90:
            k80.e r10 = (k80.e) r10
            java.lang.String r7 = r7.f317869d
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r9 = "RemuxChain doWork finish >> "
            r8.<init>(r9)
            boolean r9 = r10.f287110a
            r8.append(r9)
            java.lang.String r9 = " code: "
            r8.append(r9)
            int r9 = r10.f287111b
            r8.append(r9)
            java.lang.String r8 = r8.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r7, r8, r3)
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: oc4.b0.aa(java.lang.String, java.lang.String, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public void da(Activity activity, int i16, RecordConfigProvider configProvider) {
        kotlin.jvm.internal.o.g(activity, "activity");
        kotlin.jvm.internal.o.g(configProvider, "configProvider");
        m2.j(this.f317869d, "jumpVideoCompositionRemuxUI", null);
        Intent intent = new Intent(activity, (Class<?>) VideoCompositionRemuxUI.class);
        intent.putExtra("KEY_PARAMS_CONFIG", configProvider);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.k(activity, arrayList.toArray(), "com/tencent/mm/plugin/vlog/ui/video/remux/api_Impl/VideoJumperApiImpl", "jumpVideoCompositionRemuxUI", "(Landroid/app/Activity;ILcom/tencent/mm/plugin/recordvideo/jumper/RecordConfigProvider;)V", "android/app/Activity", "startActivityForResult", "(Landroid/content/Intent;I)V");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object fa(com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider r9, kotlin.coroutines.Continuation r10) {
        /*
            r8 = this;
            boolean r0 = r10 instanceof oc4.a0
            if (r0 == 0) goto L13
            r0 = r10
            oc4.a0 r0 = (oc4.a0) r0
            int r1 = r0.f317867h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f317867h = r1
            goto L18
        L13:
            oc4.a0 r0 = new oc4.a0
            r0.<init>(r8, r10)
        L18:
            java.lang.Object r10 = r0.f317865f
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f317867h
            kk3.e0 r3 = kk3.e0.f290924a
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L3a
            if (r2 != r4) goto L32
            java.lang.Object r9 = r0.f317864e
            com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider r9 = (com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider) r9
            java.lang.Object r0 = r0.f317863d
            oc4.b0 r0 = (oc4.b0) r0
            kotlin.ResultKt.throwOnFailure(r10)
            goto L80
        L32:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L3a:
            kotlin.ResultKt.throwOnFailure(r10)
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            java.lang.String r2 = "videoCompositionRemuxVideoApi >> configProvider: "
            r10.<init>(r2)
            r10.append(r9)
            java.lang.String r10 = r10.toString()
            java.lang.String r2 = r8.f317869d
            com.tencent.mm.sdk.platformtools.m2.j(r2, r10, r5)
            java.lang.String r10 = r9.A
            java.lang.String r6 = "inputVideoPath"
            kotlin.jvm.internal.o.f(r10, r6)
            kk3.d0 r10 = r3.a(r10)
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r7 = "inputVideoInfo\uff1a "
            r6.<init>(r7)
            r6.append(r10)
            java.lang.String r10 = r6.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r2, r10, r5)
            pc4.e r10 = new pc4.e
            r10.<init>()
            r0.f317863d = r8
            r0.f317864e = r9
            r0.f317867h = r4
            java.lang.Object r10 = r10.a(r9, r0)
            if (r10 != r1) goto L7f
            return r1
        L7f:
            r0 = r8
        L80:
            k80.e r10 = (k80.e) r10
            java.lang.String r9 = r9.B
            java.lang.String r1 = "outputVideoPath"
            kotlin.jvm.internal.o.f(r9, r1)
            kk3.d0 r9 = r3.a(r9)
            java.lang.String r0 = r0.f317869d
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "outputInfo: "
            r1.<init>(r2)
            r1.append(r9)
            java.lang.String r9 = r1.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r0, r9, r5)
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: oc4.b0.fa(com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
