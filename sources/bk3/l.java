package bk3;

import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.recordvideo.ui.editor.MusicLrcView;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.x8;
import hj3.w1;
import java.util.ArrayList;

/* loaded from: classes12.dex */
public final class l extends k {

    /* renamed from: i, reason: collision with root package name */
    public final di5.a f16843i;

    /* renamed from: m, reason: collision with root package name */
    public final int f16844m;

    public l(di5.p pVar, pj3.b bVar, boolean z16, di5.a aVar) {
        super(pVar, bVar, z16);
        this.f16843i = aVar;
        this.f16844m = is4.a.d(a3.f181960a, R.color.ace);
    }

    @Override // bk3.d
    public void p(TextView textView, ArrayList singers) {
        kotlin.jvm.internal.o.g(textView, "textView");
        kotlin.jvm.internal.o.g(singers, "singers");
        String strC1 = x8.c1(singers, ",");
        di5.a aVar = this.f16843i;
        String str = aVar != null ? (String) aVar.invoke() : null;
        w1 w1Var = MusicLrcView.f146811o;
        kotlin.jvm.internal.o.d(strC1);
        textView.setText(w1Var.a(strC1, str, this.f16844m));
    }

    @Override // bk3.d
    public void u(TextView textView, String str) {
        kotlin.jvm.internal.o.g(textView, "textView");
        if (str == null) {
            str = "";
        }
        di5.a aVar = this.f16843i;
        textView.setText(MusicLrcView.f146811o.a(str, aVar != null ? (String) aVar.invoke() : null, this.f16844m));
    }
}
