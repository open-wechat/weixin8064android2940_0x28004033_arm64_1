package ld5;

import gd5.k;
import gd5.l;

/* loaded from: classes15.dex */
public abstract class e extends k {

    /* renamed from: c */
    public final Object f297893c;

    public e() {
        super(-1);
        this.f297893c = null;
    }

    @Override // gd5.k
    public String toString() {
        Object obj = this.f297893c;
        return obj == null ? super.toString() : String.format("total: %s, extData: %s", super.toString(), obj.toString());
    }

    public e(int i16, String str, Object obj) {
        super(i16, str);
        this.f297893c = null;
        if (i16 == 1008) {
            this.f237617b = "not initialized yet. please make sure you've already called SoterWrapperApi.init(...) and call backed";
        } else if (i16 == 1011) {
            this.f237617b = "context instance already released. should not happen normally, you can try to call again";
        } else if (i16 == 1019) {
            this.f237617b = "upload or verify signature in server side failed";
        } else if (i16 == 1013) {
            this.f237617b = "there must be at least 1 biometric enrolled in system to complete this process. please check it previously";
        } else if (i16 != 1014) {
            switch (i16) {
                case 1002:
                    this.f237617b = "get support soter failed remotely";
                    break;
                case 1003:
                    this.f237617b = "upload app secure key";
                    break;
                case 1004:
                    this.f237617b = "upload auth key failed";
                    break;
            }
        } else {
            this.f237617b = "get challenge failed";
        }
        if (!l.b(str)) {
            this.f237617b = str;
        }
        this.f297893c = obj;
    }

    public e(int i16) {
        this(i16, "", null);
    }

    public e(int i16, Object obj) {
        this(i16, "", obj);
    }
}
