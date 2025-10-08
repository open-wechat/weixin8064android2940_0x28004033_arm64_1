package vc;

import org.json.JSONException;

/* loaded from: classes6.dex */
public class j implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f380914d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ k f380915e;

    public j(k kVar, String str) {
        this.f380915e = kVar;
        this.f380914d = str;
    }

    @Override // java.lang.Runnable
    public void run() throws JSONException {
        this.f380915e.b(this.f380914d, false);
    }
}
