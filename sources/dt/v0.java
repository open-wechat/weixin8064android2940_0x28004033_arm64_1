package dt;

import android.content.Context;
import android.content.res.Resources;
import android.text.SpannableString;
import android.view.ContextMenu;
import android.view.View;
import com.tencent.mm.R;
import org.json.JSONException;
import tw4.g4;
import tw4.n4;
import vr.s1;

/* loaded from: classes7.dex */
public final class v0 implements n4 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f215913a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ o55.r f215914b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ SpannableString f215915c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a1 f215916d;

    public v0(Context context, o55.r rVar, SpannableString spannableString, a1 a1Var) {
        this.f215913a = context;
        this.f215914b = rVar;
        this.f215915c = spannableString;
        this.f215916d = a1Var;
    }

    @Override // tw4.n4
    public void a(g4 contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) throws JSONException {
        kotlin.jvm.internal.o.g(contextMenu, "contextMenu");
        Context context = this.f215913a;
        contextMenu.c(0, 1, 0, context.getString(R.string.f46330sr), R.raw.icons_filled_copy);
        int i16 = s1.f385572d1;
        bv4.m mVarC = bv4.n0.c(s1.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        o55.r rVar = this.f215914b;
        Resources resources = context.getResources();
        SpannableString spannableString = this.f215915c;
        a1 a1Var = this.f215916d;
        String strT = a1Var.f215885e.t();
        String strR = a1Var.f215885e.r();
        Long lS = a1Var.f215885e.s();
        pz4.g0.a(rVar, contextMenu, resources, spannableString, strT, strR, lS != null ? lS.longValue() : 0L, 2);
    }
}
