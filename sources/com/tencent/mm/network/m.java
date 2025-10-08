package com.tencent.mm.network;

import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.x8;
import java.net.Inet4Address;
import java.net.InetAddress;
import java.net.URL;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public class m {

    /* renamed from: a */
    public final String f67935a;

    /* renamed from: b */
    public URL f67936b;

    /* renamed from: c */
    public String f67937c;

    /* renamed from: d */
    public int f67938d;

    /* renamed from: e */
    public final String f67939e;

    /* renamed from: f */
    public boolean f67940f;

    public m(String str) {
        this.f67935a = null;
        this.f67936b = null;
        this.f67937c = "";
        this.f67938d = 0;
        new ArrayList();
        this.f67940f = false;
        this.f67939e = str;
        try {
            URL url = new URL(str);
            this.f67936b = url;
            String host = url.getHost();
            this.f67935a = host;
            ArrayList arrayList = new ArrayList();
            l lVar = n.f67971a;
            if (lVar != null && lVar.a() != null) {
                this.f67938d = n.f67971a.a().getHostByName(host, arrayList);
                if (arrayList.size() <= 0) {
                    this.f67938d = 0;
                    return;
                }
                if (1 != this.f67938d) {
                    return;
                }
                String str2 = (String) arrayList.remove(0);
                this.f67937c = str2;
                if (a(str2)) {
                    str2 = "[" + str2 + "]";
                }
                this.f67936b = new URL(str.replaceFirst(host, str2));
                return;
            }
            Object[] objArr = new Object[2];
            l lVar2 = n.f67971a;
            objArr[0] = lVar2 == null ? "-1" : lVar2.a();
            boolean z16 = x8.f182599a;
            objArr[1] = new c4();
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.GprsSetting", "UrlRedirct ERR:AUTOAUTH NULL:%s  [%s]", objArr);
        } catch (Exception e16) {
            boolean z17 = x8.f182599a;
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.GprsSetting", "exception:%s", c4.c(e16));
        }
    }

    public final boolean a(String str) {
        try {
            return !(InetAddress.getByName(str) instanceof Inet4Address);
        } catch (Exception e16) {
            boolean z16 = x8.f182599a;
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.GprsSetting", "exception:%s", c4.c(e16));
            return !str.contains(".");
        }
    }

    public m(String str, boolean z16) {
        this.f67935a = null;
        this.f67936b = null;
        this.f67937c = "";
        this.f67938d = 0;
        ArrayList arrayList = new ArrayList();
        this.f67940f = z16;
        this.f67939e = str;
        try {
            URL url = new URL(str);
            this.f67936b = url;
            String host = url.getHost();
            this.f67935a = host;
            l lVar = n.f67971a;
            if (lVar != null && lVar.a() != null) {
                this.f67938d = n.f67971a.a().t0(host, z16, arrayList);
                if (arrayList.size() <= 0) {
                    this.f67938d = 0;
                    return;
                }
                if (1 != this.f67938d) {
                    return;
                }
                String str2 = (String) arrayList.remove(0);
                this.f67937c = str2;
                if (a(str2)) {
                    this.f67937c = "[" + this.f67937c + "]";
                }
                this.f67936b = new URL(str.replaceFirst(host, this.f67937c));
                return;
            }
            Object[] objArr = new Object[2];
            l lVar2 = n.f67971a;
            objArr[0] = lVar2 == null ? "-1" : lVar2.a();
            boolean z17 = x8.f182599a;
            objArr[1] = new c4();
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.GprsSetting", "UrlRedirct ERR:AUTOAUTH NULL:%s  [%s]", objArr);
        } catch (Exception e16) {
            boolean z18 = x8.f182599a;
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.GprsSetting", "exception:%s", c4.c(e16));
        }
    }
}
