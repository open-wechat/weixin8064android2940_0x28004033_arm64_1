package qw4;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.UpdateWxaOptionsEvent;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import dl.f00;
import nt0.n8;
import tw4.u7;

/* loaded from: classes7.dex */
public class a0 implements u0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f340704d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f340705e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f340706f;

    public a0(Context context, String str, boolean z16) {
        this.f340704d = context;
        this.f340705e = str;
        this.f340706f = z16;
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        n8.e().s(1176, this);
        if (i16 == 0 && i17 == 0) {
            return;
        }
        u7.makeText(this.f340704d, R.string.f48467hd0, 0).show();
        UpdateWxaOptionsEvent updateWxaOptionsEvent = new UpdateWxaOptionsEvent();
        String str2 = this.f340705e;
        f00 f00Var = updateWxaOptionsEvent.f52268g;
        f00Var.f212766a = str2;
        f00Var.f212767b = !this.f340706f ? 2 : 1;
        f00Var.f212768c = 2;
        updateWxaOptionsEvent.e();
    }
}
