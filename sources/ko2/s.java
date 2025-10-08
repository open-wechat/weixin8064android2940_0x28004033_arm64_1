package ko2;

import android.app.Activity;
import androidx.appcompat.app.AppCompatActivity;
import dz0.qa;
import p62.b4;
import pp2.h7;
import rg0.j1;
import wq4.al2;
import wq4.rv1;

/* loaded from: classes3.dex */
public final class s {

    /* renamed from: a, reason: collision with root package name */
    public int f292690a;

    /* renamed from: b, reason: collision with root package name */
    public String f292691b;

    /* renamed from: c, reason: collision with root package name */
    public Activity f292692c;

    /* renamed from: d, reason: collision with root package name */
    public al2 f292693d;

    /* renamed from: e, reason: collision with root package name */
    public rv1 f292694e;

    /* renamed from: f, reason: collision with root package name */
    public long f292695f;

    /* renamed from: g, reason: collision with root package name */
    public String f292696g;

    /* renamed from: h, reason: collision with root package name */
    public int f292697h;

    /* renamed from: i, reason: collision with root package name */
    public di5.p f292698i;

    /* renamed from: j, reason: collision with root package name */
    public lf0.g f292699j;

    public s(int i16, String username, Activity context, al2 contextObj, rv1 liveNoticeInfo, long j16, String enterScene, int i17, di5.p pVar) {
        kotlin.jvm.internal.o.g(username, "username");
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(contextObj, "contextObj");
        kotlin.jvm.internal.o.g(liveNoticeInfo, "liveNoticeInfo");
        kotlin.jvm.internal.o.g(enterScene, "enterScene");
        this.f292690a = i16;
        this.f292691b = username;
        this.f292692c = context;
        this.f292693d = contextObj;
        this.f292694e = liveNoticeInfo;
        this.f292695f = j16;
        this.f292696g = enterScene;
        this.f292697h = i17;
        this.f292698i = pVar;
    }

    public static final void a(s sVar, int i16) {
        sVar.getClass();
        bv4.m mVarC = bv4.n0.c(qa.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        qa qaVar = (qa) mVarC;
        String str = sVar.f292691b;
        String string = sVar.f292694e.getString(4);
        j1.d().g(qa.wg(qaVar, str, string == null ? "" : string, i16, sVar.f292693d, sVar.f292692c.getIntent().getStringExtra("key_promotion_token"), Integer.valueOf(sVar.f292697h), null, null, null, null, null, null, 4032, null));
        qa qaVar2 = (qa) bv4.n0.c(qa.class);
        String str2 = sVar.f292691b;
        String string2 = sVar.f292694e.getString(4);
        if (string2 == null) {
            string2 = "";
        }
        if (((f12.a1) qaVar2).Ia(str2, string2) == null) {
            qa qaVar3 = (qa) bv4.n0.c(qa.class);
            String str3 = sVar.f292691b;
            String string3 = sVar.f292694e.getString(4);
            if (string3 == null) {
                string3 = "";
            }
            ((f12.a1) qaVar3).da(str3, string3, sVar.f292694e);
        } else {
            qa qaVar4 = (qa) bv4.n0.c(qa.class);
            String str4 = sVar.f292691b;
            String string4 = sVar.f292694e.getString(4);
            if (string4 == null) {
                string4 = "";
            }
            rv1 rv1VarIa = ((f12.a1) qaVar4).Ia(str4, string4);
            if (rv1VarIa != null) {
                rv1VarIa.set(1, Integer.valueOf(sVar.f292694e.getInteger(1)));
            }
        }
        Activity context = sVar.f292692c;
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        ((b4) ((h7) zVar.a((AppCompatActivity) context).c(h7.class))).f324651d.v0(sVar.f292691b);
    }
}
