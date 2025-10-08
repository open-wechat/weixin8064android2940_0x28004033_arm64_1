package com.tencent.mm.pluginsdk.ui.tools;

/* loaded from: classes6.dex */
public class n6 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o6 f181345d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f181346e;

    public n6(o6 o6Var, int i16) {
        this.f181345d = o6Var;
        this.f181346e = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f181345d.onSuccess(this.f181346e);
    }
}
