package com.tencent.mm.protobuf;

import com.tencent.tmassistantsdk.downloadservice.DownloadSetting;

/* loaded from: classes9.dex */
public class j {

    /* renamed from: a, reason: collision with root package name */
    public int f181699a;

    /* renamed from: b, reason: collision with root package name */
    public String f181700b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f181701c;

    /* renamed from: d, reason: collision with root package name */
    public int f181702d;

    /* renamed from: e, reason: collision with root package name */
    public Class f181703e;

    /* renamed from: f, reason: collision with root package name */
    public Object f181704f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f181705g;

    /* renamed from: h, reason: collision with root package name */
    public String f181706h = "";

    public static j a(int i16, String str, String str2, int i17, boolean z16, Object obj) {
        j jVarC = c(i16, str, i17, z16, obj);
        jVarC.f181705g = true;
        jVarC.f181706h = str2;
        return jVarC;
    }

    public static j b(int i16, String str, int i17, boolean z16, Class cls, Object obj) {
        j jVar = new j();
        jVar.f181699a = i16;
        jVar.f181700b = str;
        jVar.f181701c = z16;
        jVar.f181702d = i17;
        jVar.f181703e = cls;
        jVar.f181704f = obj;
        return jVar;
    }

    public static j c(int i16, String str, int i17, boolean z16, Object obj) {
        j jVar = new j();
        jVar.f181699a = i16;
        jVar.f181700b = str;
        jVar.f181701c = z16;
        jVar.f181702d = i17;
        jVar.f181704f = obj;
        return jVar;
    }

    public static j d(int i16, String str, String str2, int i17, boolean z16, Class cls, Object obj) {
        j jVarB = b(i16, str, i17, z16, cls, obj);
        jVarB.f181706h = str2;
        return jVarB;
    }

    public static j e(int i16, String str, String str2, int i17, boolean z16, Object obj) {
        j jVarC = c(i16, str, i17, z16, obj);
        jVarC.f181705g = false;
        jVarC.f181706h = str2;
        return jVarC;
    }

    public String toString() {
        int i16 = this.f181702d;
        String simpleName = "Unknown";
        if (i16 != 8) {
            switch (i16) {
                case 1:
                    simpleName = "String";
                    break;
                case 2:
                    simpleName = "int";
                    break;
                case 3:
                    simpleName = "long";
                    break;
                case 4:
                    simpleName = "double";
                    break;
                case 5:
                    simpleName = "float";
                    break;
                case 6:
                    simpleName = "ByteString";
                    break;
                case 7:
                    simpleName = DownloadSetting.TYPE_BOOLEAN;
                    break;
                case 8:
                    simpleName = "ProtoBuf";
                    break;
            }
        } else {
            Class cls = this.f181703e;
            if (cls != null) {
                simpleName = cls.getSimpleName();
            }
        }
        Object[] objArr = new Object[4];
        objArr[0] = this.f181701c ? "repeated " : "";
        objArr[1] = this.f181700b;
        objArr[2] = Integer.valueOf(this.f181699a);
        objArr[3] = simpleName;
        return String.format("%s%s(%s): %s", objArr);
    }
}
