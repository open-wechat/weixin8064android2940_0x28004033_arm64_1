package com.tencent.mm.plugin.wallet_core.utils;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes8.dex */
public final class n0 implements Parcelable.Creator {
    public n0(kotlin.jvm.internal.i iVar) {
    }

    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        r0 r0Var;
        m0 m0Var;
        kotlin.jvm.internal.o.g(parcel, "parcel");
        l0 l0Var = m0.f170895e;
        int i16 = parcel.readInt();
        l0Var.getClass();
        m0[] m0VarArrValues = m0.values();
        int length = m0VarArrValues.length;
        int i17 = 0;
        while (true) {
            r0Var = null;
            if (i17 >= length) {
                m0Var = null;
                break;
            }
            m0Var = m0VarArrValues[i17];
            if (m0Var.f170905d == i16) {
                break;
            }
            i17++;
        }
        m0 m0Var2 = m0Var == null ? m0.f170896f : m0Var;
        q0 q0Var = r0.f170942e;
        int i18 = parcel.readInt();
        q0Var.getClass();
        r0[] r0VarArrValues = r0.values();
        int length2 = r0VarArrValues.length;
        int i19 = 0;
        while (true) {
            if (i19 >= length2) {
                break;
            }
            r0 r0Var2 = r0VarArrValues[i19];
            if (r0Var2.f170947d == i18) {
                r0Var = r0Var2;
                break;
            }
            i19++;
        }
        r0 r0Var3 = r0Var == null ? r0.f170943f : r0Var;
        p0 p0VarA = p0.f170927e.a(parcel.readInt());
        String string = parcel.readString();
        String str = string == null ? "" : string;
        String string2 = parcel.readString();
        String str2 = string2 == null ? "" : string2;
        String string3 = parcel.readString();
        String str3 = string3 == null ? "" : string3;
        String string4 = parcel.readString();
        if (string4 == null) {
            string4 = "";
        }
        return new WCPaySessionInfoRecorder$JsApiPayInfo(m0Var2, r0Var3, p0VarA, str, str2, str3, string4);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new WCPaySessionInfoRecorder$JsApiPayInfo[i16];
    }
}
