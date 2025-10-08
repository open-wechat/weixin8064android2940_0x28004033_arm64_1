package r35;

import android.app.Activity;
import android.content.res.Resources;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.component.UIComponent;
import g4.w1;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.o;
import wk5.i0;
import wk5.n0;

/* loaded from: classes3.dex */
public final class e extends UIComponent {

    /* renamed from: d */
    public final oh5.g f341838d;

    /* renamed from: e */
    public final oh5.g f341839e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(AppCompatActivity activity) {
        super(activity);
        o.g(activity, "activity");
        this.f341838d = oh5.h.a(new c(this));
        this.f341839e = oh5.h.a(d.f341837d);
    }

    public final String B3() {
        View decorView = getActivity().getWindow().getDecorView();
        o.f(decorView, "getDecorView(...)");
        StringBuilder sb6 = new StringBuilder();
        sb6.append(E3(decorView, 0));
        sb6.append("\n *** styleInfo:");
        Window window = getActivity().getWindow();
        o.f(window, "getWindow(...)");
        sb6.append(v45.c.b(window, true));
        sb6.append(" ***");
        return sb6.toString();
    }

    public final List C3(String str) {
        List<String> listB0 = n0.b0(str, new String[]{"\n"}, false, 0, 6, null);
        ArrayList arrayList = new ArrayList();
        StringBuilder sb6 = new StringBuilder();
        int i16 = 0;
        for (String str2 : listB0) {
            if (i16 >= 100) {
                String string = sb6.toString();
                o.f(string, "toString(...)");
                arrayList.add(string);
                sb6 = new StringBuilder();
                i16 = 0;
            }
            sb6.append(str2);
            sb6.append("\n");
            i16++;
        }
        if (sb6.length() > 0) {
            String string2 = sb6.toString();
            o.f(string2, "toString(...)");
            arrayList.add(string2);
        }
        return arrayList;
    }

    public final boolean D3() {
        return ((Boolean) ((oh5.n) this.f341839e).getValue()).booleanValue();
    }

    public final String E3(View view, int i16) throws Resources.NotFoundException {
        if (!(view instanceof ViewGroup)) {
            return F3(view, i16);
        }
        String strF3 = F3(view, i16);
        w1 w1Var = new w1((ViewGroup) view);
        while (w1Var.hasNext()) {
            strF3 = strF3 + '\n' + E3((View) w1Var.next(), i16 + 1);
        }
        return strF3;
    }

    public final String F3(View view, int i16) throws Resources.NotFoundException {
        String resourceEntryName;
        String str = "";
        o.g(view, "<this>");
        try {
            resourceEntryName = a3.f181960a.getResources().getResourceEntryName(view.getId());
            o.d(resourceEntryName);
        } catch (Exception unused) {
            resourceEntryName = "";
        }
        String str2 = (String) ph5.n0.g0(n0.b0(view.getClass().getName(), new String[]{"."}, false, 0, 6, null));
        String strQ = i16 > 0 ? i0.q("-", i16) : "";
        String str3 = "[l:" + view.getLeft() + " top:" + view.getTop() + " r:" + view.getRight() + " b:" + view.getBottom() + " h:" + view.getHeight() + " w:" + view.getWidth() + " y:" + view.getTranslationY() + " x:" + view.getTranslationX() + " v:" + view.getVisibility() + " c:" + view.hasOnClickListeners() + ']';
        StringBuilder sb6 = new StringBuilder();
        sb6.append(strQ);
        sb6.append(str2);
        if (!n0.K(resourceEntryName)) {
            str = "(" + resourceEntryName + ')';
        }
        sb6.append(str);
        sb6.append(' ');
        sb6.append(str3);
        return sb6.toString();
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onStart() {
        super.onStart();
        StringBuilder sb6 = new StringBuilder("onStart() registerScreenCaptureCallback sdk:");
        int i16 = Build.VERSION.SDK_INT;
        sb6.append(i16);
        sb6.append(" switch:");
        sb6.append(D3());
        m2.j("MicroMsg.ScreenShotPrintLayoutUIC", sb6.toString(), null);
        if (i16 < 34 || !D3()) {
            return;
        }
        getActivity().registerScreenCaptureCallback(getActivity().getMainExecutor(), (Activity.ScreenCaptureCallback) ((oh5.n) this.f341838d).getValue());
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onStop() {
        super.onStop();
        StringBuilder sb6 = new StringBuilder("onStop() unregisterScreenCaptureCallback sdk:");
        int i16 = Build.VERSION.SDK_INT;
        sb6.append(i16);
        sb6.append(" switch:");
        sb6.append(D3());
        m2.j("MicroMsg.ScreenShotPrintLayoutUIC", sb6.toString(), null);
        if (i16 < 34 || !D3()) {
            return;
        }
        getActivity().unregisterScreenCaptureCallback((Activity.ScreenCaptureCallback) ((oh5.n) this.f341838d).getValue());
    }
}
