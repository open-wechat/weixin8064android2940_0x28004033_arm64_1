package ib;

import java.util.HashMap;

/* loaded from: classes14.dex */
public class b {

    /* renamed from: d, reason: collision with root package name */
    public String f269040d;

    /* renamed from: h, reason: collision with root package name */
    public String f269044h;

    /* renamed from: a, reason: collision with root package name */
    public String f269037a = "http://";

    /* renamed from: b, reason: collision with root package name */
    public String f269038b = "GET";

    /* renamed from: c, reason: collision with root package name */
    public String f269039c = "";

    /* renamed from: e, reason: collision with root package name */
    public String f269041e = "";

    /* renamed from: f, reason: collision with root package name */
    public String f269042f = "";

    /* renamed from: i, reason: collision with root package name */
    public int f269045i = 0;

    /* renamed from: j, reason: collision with root package name */
    public int f269046j = 2;

    /* renamed from: g, reason: collision with root package name */
    public HashMap f269043g = new HashMap();

    public b() {
        this.f269040d = "";
        this.f269040d = kb.b.b();
    }

    public void a() {
        if (this.f269045i < this.f269046j) {
            this.f269040d = this.f269039c;
            this.f269044h = this.f269037a + h.a(this.f269040d, "") + this.f269041e;
            this.f269045i = this.f269045i + 1;
        }
    }
}
