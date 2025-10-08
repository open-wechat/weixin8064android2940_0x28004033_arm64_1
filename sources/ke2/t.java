package ke2;

import android.text.Editable;
import android.widget.EditText;
import android.widget.TextView;
import com.tencent.mm.plugin.finder.live.widget.bv;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import java.util.Collections;
import kotlinx.coroutines.o2;
import kotlinx.coroutines.q2;
import kotlinx.coroutines.y0;

/* loaded from: classes9.dex */
public final class t extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x f288920d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(x xVar) {
        super(0);
        this.f288920d = xVar;
    }

    @Override // di5.a
    public Object invoke() {
        String string;
        Editable text;
        x xVar = this.f288920d;
        EditText editText = xVar.f288933i;
        if (editText == null || (text = editText.getText()) == null || (string = text.toString()) == null) {
            string = "";
        }
        if (xVar.f288941t) {
            xVar.f288941t = false;
            EditText editText2 = xVar.f288933i;
            if (editText2 != null) {
                editText2.setSelection(string.length());
            }
        } else {
            if (string.length() == 0) {
                WeImageView weImageView = xVar.f288934m;
                if (weImageView != null) {
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList.add(8);
                    Collections.reverse(arrayList);
                    ie0.a.d(weImageView, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/widget/requestsong/FinderLiveRequestSongSearchWidget$initSearchView$3", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    weImageView.setVisibility(((Integer) arrayList.get(0)).intValue());
                    ie0.a.f(weImageView, "com/tencent/mm/plugin/finder/live/widget/requestsong/FinderLiveRequestSongSearchWidget$initSearchView$3", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
            } else {
                xVar.f288931g.invoke();
                bv bvVar = xVar.f288939r;
                if (bvVar != null) {
                    bvVar.e();
                }
                bv bvVar2 = xVar.f288940s;
                if (bvVar2 != null) {
                    bvVar2.b();
                }
                q2 q2Var = xVar.f288942u;
                if (q2Var != null) {
                    o2.a(q2Var, null, 1, null);
                }
                xVar.f288942u = kotlinx.coroutines.l.d(y0.b(), null, null, new s(xVar, string, null), 3, null);
                WeImageView weImageView2 = xVar.f288934m;
                if (weImageView2 != null) {
                    ArrayList arrayList2 = new ArrayList();
                    ThreadLocal threadLocal2 = je0.c.f279565a;
                    arrayList2.add(0);
                    Collections.reverse(arrayList2);
                    ie0.a.d(weImageView2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/widget/requestsong/FinderLiveRequestSongSearchWidget$initSearchView$3", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    weImageView2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                    ie0.a.f(weImageView2, "com/tencent/mm/plugin/finder/live/widget/requestsong/FinderLiveRequestSongSearchWidget$initSearchView$3", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
                TextView textView = xVar.f288935n;
                if (textView != null) {
                    ArrayList arrayList3 = new ArrayList();
                    ThreadLocal threadLocal3 = je0.c.f279565a;
                    arrayList3.add(0);
                    Collections.reverse(arrayList3);
                    ie0.a.d(textView, arrayList3.toArray(), "com/tencent/mm/plugin/finder/live/widget/requestsong/FinderLiveRequestSongSearchWidget$initSearchView$3", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    textView.setVisibility(((Integer) arrayList3.get(0)).intValue());
                    ie0.a.f(textView, "com/tencent/mm/plugin/finder/live/widget/requestsong/FinderLiveRequestSongSearchWidget$initSearchView$3", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
