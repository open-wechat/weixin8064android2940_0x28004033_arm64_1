package com.tencent.mapsdk.internal;

import java.util.HashMap;
import java.util.Map;

/* loaded from: classes11.dex */
public final class d extends f {

    /* renamed from: k, reason: collision with root package name */
    private static final long f30638k = 1;

    public d() {
        h hVar = ((f) this).f30866g;
        hVar.f31135a = (short) 2;
        hVar.f31136b = (byte) 0;
        hVar.f31137c = 0;
        hVar.f31142h = 0;
        hVar.f31141g = new byte[0];
        hVar.f31143i = new HashMap();
        ((f) this).f30866g.f31144j = new HashMap();
    }

    private void a(short s16) {
        ((f) this).f30866g.f31135a = s16;
        if (s16 == 3) {
            g();
        }
    }

    private void b(int i16) {
        ((f) this).f30866g.f31142h = i16;
    }

    private void d(byte[] bArr) {
        ((f) this).f30866g.f31141g = bArr;
    }

    private short h() {
        return ((f) this).f30866g.f31135a;
    }

    private byte i() {
        return ((f) this).f30866g.f31136b;
    }

    private int j() {
        return ((f) this).f30866g.f31137c;
    }

    private int k() {
        return ((f) this).f30866g.f31142h;
    }

    private byte[] l() {
        return ((f) this).f30866g.f31141g;
    }

    private Map<String, String> m() {
        return ((f) this).f30866g.f31143i;
    }

    private Map<String, String> n() {
        return ((f) this).f30866g.f31144j;
    }

    private int o() {
        String str = ((f) this).f30866g.f31144j.get("STATUS_RESULT_CODE");
        if (str != null) {
            return Integer.parseInt(str);
        }
        return 0;
    }

    private String p() {
        String str = ((f) this).f30866g.f31144j.get("STATUS_RESULT_DESC");
        return str != null ? str : "";
    }

    private void b(Map<String, String> map) {
        ((f) this).f30866g.f31144j = map;
    }

    private void a(byte b16) {
        ((f) this).f30866g.f31136b = b16;
    }

    private void a(int i16) {
        ((f) this).f30866g.f31137c = i16;
    }

    private void a(Map<String, String> map) {
        ((f) this).f30866g.f31143i = map;
    }
}
