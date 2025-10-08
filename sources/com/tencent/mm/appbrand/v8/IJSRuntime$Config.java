package com.tencent.mm.appbrand.v8;

import com.eclipsesource.mmv8.snapshot.CreateSnapshotResult;
import com.tencent.mm.sdk.platformtools.x8;
import fk.o;
import fk.u;
import java.lang.ref.WeakReference;

/* loaded from: classes8.dex */
public class IJSRuntime$Config {

    /* renamed from: a */
    public String f51290a;

    /* renamed from: b */
    public String f51291b;

    /* renamed from: c */
    public boolean f51292c;

    /* renamed from: d */
    public byte[] f51293d;

    /* renamed from: e */
    public int f51294e;

    /* renamed from: f */
    public String f51295f;

    /* renamed from: g */
    public boolean f51296g;

    /* renamed from: h */
    public boolean f51297h;

    /* renamed from: i */
    public boolean f51298i;

    /* renamed from: j */
    public boolean f51299j;

    /* renamed from: k */
    public String f51300k;

    /* renamed from: l */
    public int f51301l;

    /* renamed from: m */
    public boolean f51302m;

    /* renamed from: n */
    public WeakReference f51303n;

    /* renamed from: o */
    public u f51304o;

    /* renamed from: p */
    public boolean f51305p;

    /* renamed from: q */
    public o f51306q;

    public IJSRuntime$Config(String str, byte[] bArr) {
        this.f51291b = null;
        this.f51292c = false;
        this.f51294e = CreateSnapshotResult.Success.INVALID_CONTEXT_INDEX;
        this.f51295f = "0";
        this.f51298i = false;
        this.f51299j = false;
        this.f51300k = "";
        this.f51301l = Integer.MIN_VALUE;
        this.f51302m = false;
        this.f51303n = null;
        this.f51305p = true;
        this.f51306q = null;
        this.f51290a = str;
        this.f51293d = bArr;
    }

    public String toString() {
        StringBuilder sb6 = new StringBuilder("Config{codeCache='");
        sb6.append(this.f51290a);
        sb6.append("', delaySaveCodeCache=");
        sb6.append(this.f51302m);
        sb6.append(", snapshotPath='");
        sb6.append(this.f51291b);
        sb6.append("', isNodeSnapshot=");
        sb6.append(this.f51292c);
        sb6.append(", snapShot=");
        sb6.append(x8.M0(this.f51293d) ? "null" : "not null");
        sb6.append(", mainContextSnapshotIndex=");
        sb6.append(this.f51294e);
        sb6.append(", nativeBuffer='");
        sb6.append(this.f51295f);
        sb6.append("', supportDirectEvaluation=");
        sb6.append(this.f51296g);
        sb6.append(", enableNativeTrans=");
        sb6.append(this.f51297h);
        sb6.append(", hasGlobalTimer=");
        sb6.append(this.f51298i);
        sb6.append(", ignoreRemainingTaskWhenLoopEnd=");
        sb6.append(this.f51299j);
        sb6.append(", globalAlias=null, jsThreadPriority=");
        sb6.append(this.f51301l);
        sb6.append(", hasComponent=");
        WeakReference weakReference = this.f51303n;
        sb6.append((weakReference == null || weakReference.get() == null) ? false : true);
        sb6.append(", hasBufferStore=");
        sb6.append(this.f51304o != null);
        sb6.append(", enableJavaConsole=");
        sb6.append(this.f51305p);
        sb6.append('}');
        return sb6.toString();
    }

    public boolean useNativeBufferJNI() {
        return "1".equalsIgnoreCase(this.f51295f);
    }

    public IJSRuntime$Config() {
        this.f51290a = null;
        this.f51291b = null;
        this.f51292c = false;
        this.f51293d = null;
        this.f51294e = CreateSnapshotResult.Success.INVALID_CONTEXT_INDEX;
        this.f51295f = "0";
        this.f51298i = false;
        this.f51299j = false;
        this.f51300k = "";
        this.f51301l = Integer.MIN_VALUE;
        this.f51302m = false;
        this.f51303n = null;
        this.f51305p = true;
        this.f51306q = null;
    }
}
