package uw0;

import java.util.ArrayList;

/* loaded from: classes13.dex */
public final class a1 extends q0 {

    /* renamed from: e, reason: collision with root package name */
    public final String f376290e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f376291f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a1(boolean z16, String title, ArrayList sampleWordings, String templateId, String voiceMediaUrl, int i16) {
        super(z16, title, sampleWordings, templateId, i16);
        kotlin.jvm.internal.o.g(title, "title");
        kotlin.jvm.internal.o.g(sampleWordings, "sampleWordings");
        kotlin.jvm.internal.o.g(templateId, "templateId");
        kotlin.jvm.internal.o.g(voiceMediaUrl, "voiceMediaUrl");
        this.f376290e = voiceMediaUrl;
    }
}
