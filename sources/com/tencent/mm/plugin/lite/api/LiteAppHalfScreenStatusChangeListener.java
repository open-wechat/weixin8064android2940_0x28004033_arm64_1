package com.tencent.mm.plugin.lite.api;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.ResultReceiver;

/* loaded from: classes12.dex */
public class LiteAppHalfScreenStatusChangeListener implements Parcelable {
    public static final Parcelable.Creator<LiteAppHalfScreenStatusChangeListener> CREATOR = new l();

    /* renamed from: d */
    public final Boolean f134922d;

    /* renamed from: e */
    public final ResultReceiver f134923e;

    /* renamed from: com.tencent.mm.plugin.lite.api.LiteAppHalfScreenStatusChangeListener$1 */
    class AnonymousClass1 extends ResultReceiver {
        public AnonymousClass1(Handler handler) {
            super(handler);
        }

        @Override // android.os.ResultReceiver
        public void onReceiveResult(int i16, Bundle bundle) {
            if (bundle != null) {
                int iOrdinal = m.values()[bundle.getInt("KEY_ACTION", 0)].ordinal();
                LiteAppHalfScreenStatusChangeListener liteAppHalfScreenStatusChangeListener = LiteAppHalfScreenStatusChangeListener.this;
                switch (iOrdinal) {
                    case 1:
                        liteAppHalfScreenStatusChangeListener.g();
                        break;
                    case 2:
                        liteAppHalfScreenStatusChangeListener.f();
                        break;
                    case 3:
                        liteAppHalfScreenStatusChangeListener.c();
                        break;
                    case 4:
                        liteAppHalfScreenStatusChangeListener.b();
                        break;
                    case 5:
                        liteAppHalfScreenStatusChangeListener.getClass();
                        break;
                    case 6:
                        liteAppHalfScreenStatusChangeListener.d();
                        break;
                    case 7:
                        liteAppHalfScreenStatusChangeListener.l();
                        break;
                    case 8:
                        liteAppHalfScreenStatusChangeListener.getClass();
                        break;
                    case 9:
                        liteAppHalfScreenStatusChangeListener.getClass();
                        break;
                    case 10:
                        liteAppHalfScreenStatusChangeListener.getClass();
                        break;
                    case 11:
                        liteAppHalfScreenStatusChangeListener.i();
                        break;
                    case 12:
                        liteAppHalfScreenStatusChangeListener.h();
                        break;
                    case 13:
                        liteAppHalfScreenStatusChangeListener.getClass();
                        break;
                    case 14:
                        liteAppHalfScreenStatusChangeListener.getClass();
                        break;
                    case 15:
                        liteAppHalfScreenStatusChangeListener.e(bundle.getInt("KEY_CUR_HEIGHT", 0), bundle.getInt("BASE_HEIGHT", 0));
                        break;
                }
            }
        }
    }

    public LiteAppHalfScreenStatusChangeListener(Boolean bool) {
        this.f134922d = bool;
        this.f134923e = new ResultReceiver(new Handler(Looper.getMainLooper())) { // from class: com.tencent.mm.plugin.lite.api.LiteAppHalfScreenStatusChangeListener.1
            public AnonymousClass1(Handler handler) {
                super(handler);
            }

            @Override // android.os.ResultReceiver
            public void onReceiveResult(int i16, Bundle bundle) {
                if (bundle != null) {
                    int iOrdinal = m.values()[bundle.getInt("KEY_ACTION", 0)].ordinal();
                    LiteAppHalfScreenStatusChangeListener liteAppHalfScreenStatusChangeListener = LiteAppHalfScreenStatusChangeListener.this;
                    switch (iOrdinal) {
                        case 1:
                            liteAppHalfScreenStatusChangeListener.g();
                            break;
                        case 2:
                            liteAppHalfScreenStatusChangeListener.f();
                            break;
                        case 3:
                            liteAppHalfScreenStatusChangeListener.c();
                            break;
                        case 4:
                            liteAppHalfScreenStatusChangeListener.b();
                            break;
                        case 5:
                            liteAppHalfScreenStatusChangeListener.getClass();
                            break;
                        case 6:
                            liteAppHalfScreenStatusChangeListener.d();
                            break;
                        case 7:
                            liteAppHalfScreenStatusChangeListener.l();
                            break;
                        case 8:
                            liteAppHalfScreenStatusChangeListener.getClass();
                            break;
                        case 9:
                            liteAppHalfScreenStatusChangeListener.getClass();
                            break;
                        case 10:
                            liteAppHalfScreenStatusChangeListener.getClass();
                            break;
                        case 11:
                            liteAppHalfScreenStatusChangeListener.i();
                            break;
                        case 12:
                            liteAppHalfScreenStatusChangeListener.h();
                            break;
                        case 13:
                            liteAppHalfScreenStatusChangeListener.getClass();
                            break;
                        case 14:
                            liteAppHalfScreenStatusChangeListener.getClass();
                            break;
                        case 15:
                            liteAppHalfScreenStatusChangeListener.e(bundle.getInt("KEY_CUR_HEIGHT", 0), bundle.getInt("BASE_HEIGHT", 0));
                            break;
                    }
                }
            }
        };
    }

    public final void a(m mVar) {
        if (mVar == m.HEIGHT_CHANGED) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putInt("KEY_ACTION", mVar.ordinal());
        this.f134923e.send(0, bundle);
    }

    public void b() {
    }

    public void c() {
    }

    public void d() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public void e(int i16, int i17) {
    }

    public void f() {
    }

    public void g() {
    }

    public void h() {
    }

    public void i() {
    }

    public void l() {
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        this.f134923e.writeToParcel(parcel, i16);
        parcel.writeInt(this.f134922d.booleanValue() ? 1 : 0);
    }

    public LiteAppHalfScreenStatusChangeListener(Parcel parcel) {
        this.f134923e = (ResultReceiver) ResultReceiver.CREATOR.createFromParcel(parcel);
        this.f134922d = Boolean.valueOf(parcel.readInt() == 1);
    }
}
