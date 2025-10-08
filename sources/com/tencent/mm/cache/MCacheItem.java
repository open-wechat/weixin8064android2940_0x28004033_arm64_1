package com.tencent.mm.cache;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import ht4.f0;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.HashMap;
import ul.q;
import ul.r;

/* loaded from: classes9.dex */
public class MCacheItem implements Parcelable {
    public static final Parcelable.Creator<MCacheItem> CREATOR = new q();

    /* renamed from: d, reason: collision with root package name */
    public f0 f60708d;

    public MCacheItem(Parcel parcel) throws IllegalAccessException, ClassNotFoundException, IllegalArgumentException, InvocationTargetException {
        f0 f0Var = null;
        try {
            Class<?> cls = Class.forName(parcel.readString());
            try {
                this.f60708d = (f0) cls.newInstance();
            } catch (Exception unused) {
            }
            for (Field field : f0.getValidFields(cls)) {
                Method method = (Method) ((HashMap) r.f373967b).get(field.getType());
                if (method != null) {
                    try {
                        method.invoke(null, parcel, field, this.f60708d);
                    } catch (Exception e16) {
                        boolean z16 = x8.f182599a;
                        m2.e("MicroMsg.MCacheItem", "exception:%s", c4.c(e16));
                    }
                }
            }
            f0Var = this.f60708d;
        } catch (Exception e17) {
            boolean z17 = x8.f182599a;
            m2.e("MicroMsg.MCacheItem", "exception:%s", c4.c(e17));
        }
        this.f60708d = f0Var;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        parcel.writeString(this.f60708d.getClass().getName());
        for (Field field : f0.getValidFields(this.f60708d.getClass())) {
            Method method = (Method) ((HashMap) r.f373966a).get(field.getType());
            if (method != null) {
                try {
                    method.invoke(null, parcel, field, this.f60708d);
                } catch (Exception e16) {
                    boolean z16 = x8.f182599a;
                    m2.e("MicroMsg.MCacheItem", "exception:%s", c4.c(e16));
                }
            }
        }
    }

    public MCacheItem(f0 f0Var) {
        this.f60708d = f0Var;
    }
}
