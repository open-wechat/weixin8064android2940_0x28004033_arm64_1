package com.tencent.mm.mj_template.sns.compose.widget;

/* loaded from: classes6.dex */
public abstract class l5 {

    /* renamed from: d, reason: collision with root package name */
    public static int f65954d;

    /* renamed from: a, reason: collision with root package name */
    public final String f65955a;

    /* renamed from: b, reason: collision with root package name */
    public final r f65956b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f65957c;

    public l5(String str, r rVar, boolean z16, int i16, kotlin.jvm.internal.i iVar) {
        rVar = (i16 & 2) != 0 ? new r(false, str, "MicroMsg.SnsTemplateListData.SelectedState") : rVar;
        z16 = (i16 & 4) != 0 ? true : z16;
        this.f65955a = str;
        this.f65956b = rVar;
        this.f65957c = z16;
    }
}
