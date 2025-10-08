package d35;

import com.tencent.mm.R;
import com.tencent.mm.pluginsdk.ui.MultiSelectContactView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class l0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ m0 f207909d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l0(m0 m0Var) {
        super(1);
        this.f207909d = m0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        x25.l0 state = (x25.l0) obj;
        kotlin.jvm.internal.o.g(state, "state");
        ft4.d dVar = state.f233567d;
        if (dVar != null && (dVar instanceof x25.q)) {
            m0 m0Var = this.f207909d;
            String stringExtra = m0Var.getActivity().getIntent().getStringExtra("KEY_PRE_SELECT_CONTACT_USERNAME_LIST_STRING");
            if (stringExtra != null) {
                List listB0 = wk5.n0.b0(stringExtra, new String[]{","}, false, 0, 6, null);
                ArrayList arrayList = new ArrayList();
                Iterator it = listB0.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    if (((String) next).length() > 0) {
                        arrayList.add(next);
                    }
                }
                if (!(!arrayList.isEmpty())) {
                    arrayList = null;
                }
                if (arrayList != null) {
                    ((MultiSelectContactView) m0Var.getRootView().findViewById(R.id.cek)).post(new k0(m0Var, arrayList));
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
