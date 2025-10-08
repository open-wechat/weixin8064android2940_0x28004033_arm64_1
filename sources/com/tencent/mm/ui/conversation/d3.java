package com.tencent.mm.ui.conversation;

/* loaded from: classes9.dex */
public class d3 implements y34.a {

    /* renamed from: a */
    public float f194729a = -1.0f;

    /* renamed from: b */
    public long f194730b = 4294967296L;

    /* renamed from: c */
    public int f194731c = -1;

    /* renamed from: d */
    public float f194732d = -1.0f;

    /* renamed from: e */
    public long f194733e = 4294967296L;

    /* renamed from: f */
    public long f194734f = 4294967296L;

    /* renamed from: g */
    public int f194735g = -1;

    /* renamed from: h */
    public final /* synthetic */ y34.a f194736h;

    public d3(ConversationListView conversationListView, y34.a aVar) {
        this.f194736h = aVar;
    }

    @Override // y34.a
    public void a(float f16, int i16, int i17) {
        y34.a aVar = this.f194736h;
        if (aVar != null) {
            if (Float.compare(this.f194729a, f16) == 0 && this.f194730b == i16 && this.f194731c == i17) {
                return;
            }
            aVar.a(f16, i16, i17);
            this.f194729a = f16;
            this.f194730b = i16;
            this.f194731c = i17;
        }
    }

    @Override // y34.a
    public void b(boolean z16) {
        y34.a aVar = this.f194736h;
        if (aVar != null) {
            int i16 = this.f194735g;
            if (i16 != -1) {
                if ((i16 == 1) == z16) {
                    return;
                }
            }
            aVar.b(z16);
            this.f194735g = z16 ? 1 : 0;
        }
    }

    @Override // y34.a
    public void c(float f16, int i16, int i17) {
        y34.a aVar = this.f194736h;
        if (aVar != null) {
            if (Float.compare(this.f194732d, f16) == 0 && this.f194733e == i16 && this.f194734f == i17) {
                return;
            }
            aVar.c(f16, i16, i17);
            this.f194732d = f16;
            this.f194733e = i16;
            this.f194734f = i17;
        }
    }
}
