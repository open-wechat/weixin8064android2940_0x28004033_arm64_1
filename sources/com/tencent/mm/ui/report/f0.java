package com.tencent.mm.ui.report;

import com.tencent.mm.autogen.mmdata.rpt.VoiceBreakPointConPlayStruct;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;

/* loaded from: classes7.dex */
public abstract class f0 {
    public static final void a(boolean z16, boolean z17, long j16, String voiceId, long j17, long j18, long j19) {
        o.g(voiceId, "voiceId");
        m2.j("Report25041", "report() called with: isC2C = " + z17 + ", actionType = " + j16 + ", voiceId = " + voiceId + ", totalTime = " + j17 + ", stopReason = " + j18 + ", playTime = " + j19, null);
        VoiceBreakPointConPlayStruct voiceBreakPointConPlayStruct = new VoiceBreakPointConPlayStruct();
        voiceBreakPointConPlayStruct.f58761d = !z16 ? 0L : z17 ? 1L : 2L;
        voiceBreakPointConPlayStruct.f58762e = j16;
        voiceBreakPointConPlayStruct.f58763f = voiceBreakPointConPlayStruct.b("ActionResult", "0", true);
        voiceBreakPointConPlayStruct.f58764g = voiceBreakPointConPlayStruct.b("VoiceId", voiceId, true);
        voiceBreakPointConPlayStruct.f58765h = j17;
        voiceBreakPointConPlayStruct.f58766i = j18;
        voiceBreakPointConPlayStruct.f58767j = j19;
        voiceBreakPointConPlayStruct.k();
    }
}
