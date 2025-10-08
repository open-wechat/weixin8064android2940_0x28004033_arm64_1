package bk3;

import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.recordvideo.ui.editor.MusicLrcView;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.x8;
import hj3.w1;
import java.util.ArrayList;

/* loaded from: classes12.dex */
public final class s extends r {

    /* renamed from: n, reason: collision with root package name */
    public final di5.a f16856n;

    /* renamed from: o, reason: collision with root package name */
    public final int f16857o;

    public s(di5.p pVar, di5.a aVar) {
        super(pVar);
        this.f16856n = aVar;
        this.f16857o = is4.a.d(a3.f181960a, R.color.ace);
    }

    @Override // bk3.d
    public void p(TextView textView, ArrayList singers) {
        kotlin.jvm.internal.o.g(textView, "textView");
        kotlin.jvm.internal.o.g(singers, "singers");
        String strC1 = x8.c1(singers, ",");
        di5.a aVar = this.f16856n;
        String str = aVar != null ? (String) aVar.invoke() : null;
        w1 w1Var = MusicLrcView.f146811o;
        kotlin.jvm.internal.o.d(strC1);
        textView.setText(w1Var.a(strC1, str, this.f16857o));
    }

    @Override // bk3.d
    public void u(TextView textView, String str) {
        kotlin.jvm.internal.o.g(textView, "textView");
        if (str == null) {
            str = "";
        }
        di5.a aVar = this.f16856n;
        textView.setText(MusicLrcView.f146811o.a(str, aVar != null ? (String) aVar.invoke() : null, this.f16857o));
    }
}
