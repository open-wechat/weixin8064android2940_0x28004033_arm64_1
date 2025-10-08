package pg2;

import android.content.res.Resources;
import android.text.TextUtils;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.extension.reddot.k9;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedList;
import java.util.List;
import oh5.f0;

/* loaded from: classes9.dex */
public final class s extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y f327063d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f327064e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f327065f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ LinkedList f327066g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(y yVar, String str, boolean z16, LinkedList linkedList) {
        super(0);
        this.f327063d = yVar;
        this.f327064e = str;
        this.f327065f = z16;
        this.f327066g = linkedList;
    }

    @Override // di5.a
    public Object invoke() throws IllegalAccessException, NoSuchFieldException, Resources.NotFoundException, SecurityException, IllegalArgumentException {
        y yVar = this.f327063d;
        yVar.getClass();
        StringBuilder sb6 = new StringBuilder("setPageTitle title:");
        String str = this.f327064e;
        sb6.append(str);
        m2.j("NearbyLiveSquareTabLayoutUIC", sb6.toString(), null);
        if (!TextUtils.isEmpty(str)) {
            ((TextView) yVar.getActivity().findViewById(R.id.fnn)).setText(str);
        }
        yVar.f327072d = this.f327065f;
        List list = yVar.f327073e;
        ((LinkedList) list).addAll(this.f327066g);
        yVar.B3(list);
        if (g12.g.f235098a.b()) {
            Fragment fragment = yVar.getFragment();
            kotlin.jvm.internal.o.d(fragment);
            int integer = ((jz) d05.z.f207384a.b(fragment).a(jz.class)).J3().getInteger(5);
            if (integer == 9500001 || integer == 9500002 || integer == 9500004 || integer == 9500003) {
                m2.s("NearbyLiveSquareTabLayoutUIC", "registerRedDot return for in operation game page.", null);
            } else {
                ah0.v.x(k9.G, yVar.getActivity(), new u(yVar));
            }
        } else {
            m2.s("NearbyLiveSquareTabLayoutUIC", "registerRedDot return for no hit finder live.", null);
        }
        return f0.f319900a;
    }
}
