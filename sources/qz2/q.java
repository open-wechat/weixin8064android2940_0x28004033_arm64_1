package qz2;

import android.content.res.Resources;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.MMTextView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import wk5.n0;

/* loaded from: classes.dex */
public final class q extends c {

    /* renamed from: g, reason: collision with root package name */
    public final String f341219g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f341219g = "MicroMsg.NotFoundPanel";
    }

    @Override // qz2.c
    public String D3() {
        return this.f341219g;
    }

    @Override // qz2.c
    public void E3() {
        super.E3();
        View viewI3 = I3();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(viewI3, arrayList.toArray(), "com/tencent/mm/plugin/label/ui/label/NotFoundPanel", APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewI3.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewI3, "com/tencent/mm/plugin/label/ui/label/NotFoundPanel", APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        ((MMTextView) I3().findViewById(R.id.so9)).setOnClickListener(new p(this));
    }

    @Override // qz2.c
    public void G3(String keyword, List list) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(keyword, "keyword");
        if (list == null || (!list.isEmpty())) {
            View viewI3 = I3();
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewI3, arrayList.toArray(), "com/tencent/mm/plugin/label/ui/label/NotFoundPanel", "onSearchStateChanged", "(Ljava/lang/String;Ljava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewI3.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewI3, "com/tencent/mm/plugin/label/ui/label/NotFoundPanel", "onSearchStateChanged", "(Ljava/lang/String;Ljava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        View viewI32 = I3();
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(viewI32, arrayList2.toArray(), "com/tencent/mm/plugin/label/ui/label/NotFoundPanel", "onSearchStateChanged", "(Ljava/lang/String;Ljava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewI32.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(viewI32, "com/tencent/mm/plugin/label/ui/label/NotFoundPanel", "onSearchStateChanged", "(Ljava/lang/String;Ljava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        String string = getString(R.string.nxx);
        int I = n0.I(string, "%s", 0, false, 6, null);
        String strSubstring = string.substring(0, I);
        kotlin.jvm.internal.o.f(strSubstring, "substring(...)");
        String strSubstring2 = string.substring(I + 2);
        kotlin.jvm.internal.o.f(strSubstring2, "substring(...)");
        SpannableString spannableString = new SpannableString(strSubstring + keyword + strSubstring2);
        int length = strSubstring.length();
        spannableString.setSpan(new ForegroundColorSpan(getColor(R.color.Brand_100)), length, keyword.length() + length, 33);
        B3().setTextColor(getColor(R.color.FG_1));
        B3().setText(spannableString);
    }

    public View I3() {
        View viewFindViewById = findViewById(R.id.so8);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        return viewFindViewById;
    }

    @Override // qz2.c
    /* renamed from: J3, reason: merged with bridge method [inline-methods] */
    public MMTextView B3() {
        View viewFindViewById = I3().findViewById(R.id.so_);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        return (MMTextView) viewFindViewById;
    }
}
