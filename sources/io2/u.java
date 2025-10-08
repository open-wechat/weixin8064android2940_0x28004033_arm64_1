package io2;

import android.text.Editable;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.view.FinderPostEditText;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import j42.q0;
import java.util.ArrayList;
import wk5.n0;

/* loaded from: classes2.dex */
public final class u {

    /* renamed from: a, reason: collision with root package name */
    public w f271742a;

    /* renamed from: b, reason: collision with root package name */
    public d f271743b;

    /* renamed from: c, reason: collision with root package name */
    public a f271744c;

    public u(FinderPostEditText descTv, MMActivity activity) {
        kotlin.jvm.internal.o.g(descTv, "descTv");
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f271742a = new w(descTv, activity);
        this.f271743b = new d();
        this.f271744c = new a();
    }

    public final void a(String curDesc, Editable s16) {
        kotlin.jvm.internal.o.g(curDesc, "curDesc");
        kotlin.jvm.internal.o.g(s16, "s");
        ForegroundColorSpan[] foregroundColorSpanArr = (ForegroundColorSpan[]) s16.getSpans(0, s16.length(), ForegroundColorSpan.class);
        kotlin.jvm.internal.o.d(foregroundColorSpanArr);
        for (ForegroundColorSpan foregroundColorSpan : foregroundColorSpanArr) {
            s16.removeSpan(foregroundColorSpan);
        }
        a20 a20Var = a20.f118939a;
        if (a20Var.e()) {
            b().b(curDesc, s16);
        }
        if (a20Var.b1()) {
            w wVar = this.f271742a;
            if (wVar == null) {
                kotlin.jvm.internal.o.o("topicSuggestManager");
                throw null;
            }
            ArrayList atStringInfoList = b().f271714c;
            kotlin.jvm.internal.o.g(atStringInfoList, "atStringInfoList");
            ArrayList arrayList = (ArrayList) wVar.f271747b;
            arrayList.clear();
            arrayList.addAll(q0.g(curDesc, atStringInfoList, new v(s16)));
        }
        if (this.f271744c == null) {
            kotlin.jvm.internal.o.o("activityPostManager");
            throw null;
        }
        int I = n0.I(curDesc, "", 0, false, 6, null);
        if (x8.K0("") || I < 0) {
            return;
        }
        int i16 = I + 0;
        s16.setSpan(new ForegroundColorSpan(a3.f181960a.getResources().getColor(R.color.f36137vo)), I, i16, 17);
        s16.setSpan(new BackgroundColorSpan(a3.f181960a.getResources().getColor(R.color.f36034ss)), I, i16, 17);
    }

    public final d b() {
        d dVar = this.f271743b;
        if (dVar != null) {
            return dVar;
        }
        kotlin.jvm.internal.o.o("atManager");
        throw null;
    }
}
