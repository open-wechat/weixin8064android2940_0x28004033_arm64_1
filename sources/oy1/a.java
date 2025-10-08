package oy1;

import com.tencent.mm.sdk.platformtools.a3;

/* loaded from: classes.dex */
public class a implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f323082d;

    public a(e eVar, String str) {
        this.f323082d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        co.a.makeText(a3.f181960a, this.f323082d, 1).show();
    }
}
