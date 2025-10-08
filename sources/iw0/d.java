package iw0;

import android.content.Context;
import com.tencent.mm.pluginsdk.ui.SpeechInputLayout;
import com.tencent.mm.sdk.platformtools.w4;
import gw0.v;
import oh5.f0;

/* loaded from: classes3.dex */
public final class d extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i f273142d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f273143e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f273144f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f273145g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(i iVar, int i16, int i17, int i18) {
        super(0);
        this.f273142d = iVar;
        this.f273143e = i16;
        this.f273144f = i17;
        this.f273145g = i18;
    }

    @Override // di5.a
    public Object invoke() {
        SpeechInputLayout speechInputLayout;
        i iVar = this.f273142d;
        SpeechInputLayout speechInputLayout2 = iVar.f273156c;
        int curV2TStatus = speechInputLayout2 != null ? speechInputLayout2.getCurV2TStatus() : 0;
        Context context = iVar.f273154a;
        if (context != null && !w4.s(context)) {
            iVar.d();
        }
        int i16 = this.f273143e;
        if (i16 < 4 || i16 > 10) {
            int i17 = this.f273144f;
            if (i16 == 20) {
                v vVar = iVar.f273166m;
                if (vVar != null) {
                    vVar.g(i17 + 200000);
                }
            } else {
                int iAbs = (Math.abs(this.f273145g) * 10000000) + Math.abs(i17);
                v vVar2 = iVar.f273166m;
                if (vVar2 != null) {
                    vVar2.g(iAbs);
                }
            }
        } else {
            v vVar3 = iVar.f273166m;
            if (vVar3 != null) {
                vVar3.g(15);
            }
        }
        if (curV2TStatus >= 2 && (speechInputLayout = iVar.f273156c) != null) {
            speechInputLayout.d(1);
        }
        return f0.f319900a;
    }
}
