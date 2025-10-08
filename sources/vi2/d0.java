package vi2;

import android.text.TextWatcher;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.ui.MMActivity;
import dz0.w6;
import java.util.Iterator;
import pp2.f5;

/* loaded from: classes2.dex */
public final class d0 implements TextWatcher {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f382213d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ u0 f382214e;

    public d0(int i16, u0 u0Var) {
        this.f382213d = i16;
        this.f382214e = u0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0061  */
    @Override // android.text.TextWatcher
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void afterTextChanged(android.text.Editable r12) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 533
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: vi2.d0.afterTextChanged(android.text.Editable):void");
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
        Character chW0;
        Object next;
        if (charSequence == null || (chW0 = wk5.p0.w0(charSequence, i16)) == null || chW0.charValue() != '@' || i18 != 1) {
            return;
        }
        int i19 = i16 - 1;
        if (i19 < 0) {
            i19 = 0;
        }
        Character chW02 = wk5.p0.w0(charSequence, i19);
        if (i16 != 0) {
            Iterator it = com.tencent.mm.plugin.finder.assist.k1.f96831b.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                wk5.t tVar = (wk5.t) next;
                String strValueOf = String.valueOf(chW02);
                tVar.getClass();
                if (tVar.f393312d.matcher(strValueOf).find()) {
                    break;
                }
            }
            if (next == null) {
                return;
            }
        }
        u0 u0Var = this.f382214e;
        if (u0Var.getActivity() instanceof MMActivity) {
            f5 f5Var = (f5) bv4.n0.c(f5.class);
            AppCompatActivity activity = u0Var.getActivity();
            kotlin.jvm.internal.o.e(activity, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
            ((w6) f5Var).gf((MMActivity) activity, 20006, null, 1);
        }
    }
}
