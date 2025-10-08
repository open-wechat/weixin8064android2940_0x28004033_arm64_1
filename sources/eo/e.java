package eo;

import android.app.Activity;
import android.content.Context;
import com.tencent.mm.sdk.platformtools.a3;

/* loaded from: classes4.dex */
public class e {

    /* renamed from: a */
    public final Context f222287a;

    /* renamed from: b */
    public d f222288b;

    public e(Context context) {
        this.f222287a = null;
        this.f222288b = null;
        context = context instanceof Activity ? a3.f181960a : context;
        this.f222287a = context;
        if (h.c(8)) {
            this.f222288b = new g(context);
        }
    }

    public boolean a() {
        synchronized ("audio_lock") {
            d dVar = this.f222288b;
            if (dVar == null) {
                return false;
            }
            return ((g) dVar).a();
        }
    }

    public boolean b() {
        synchronized ("audio_lock") {
            d dVar = this.f222288b;
            if (dVar == null) {
                return false;
            }
            return ((g) dVar).c();
        }
    }
}
