package ck4;

import com.tencent.mm.sdk.platformtools.m2;
import rg0.j1;

/* loaded from: classes3.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public static final a f24602a = new a();

    public final void a(String str) {
        try {
            m2.j("MicroMsg.BrowserSettingStorageManager", "saveDefaultBrowser packageName: %s", str);
            j1.u().d().w(274528, str);
            j1.u().d().w(274576, Boolean.TRUE);
        } catch (Exception unused) {
        }
    }
}
