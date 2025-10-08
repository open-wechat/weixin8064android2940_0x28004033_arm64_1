package oj3;

import bk3.g;
import bk3.u;
import bk3.x;
import c75.s;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.o;
import ph5.c0;

/* loaded from: classes12.dex */
public abstract class c extends WxRecyclerAdapter {
    public final ArrayList H;
    public String I;

    /* renamed from: J, reason: collision with root package name */
    public int f320255J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(s itemConvertFactory, ArrayList data) {
        super(itemConvertFactory, data, false);
        o.g(itemConvertFactory, "itemConvertFactory");
        o.g(data, "data");
        this.H = data;
        this.I = "";
    }

    public static void B0(c cVar, List audios, boolean z16, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addAudioList");
        }
        if ((i16 & 2) != 0) {
            z16 = true;
        }
        cVar.getClass();
        o.g(audios, "audios");
        ArrayList arrayList = cVar.H;
        int size = arrayList.size();
        arrayList.removeIf(a.f320253a);
        int size2 = arrayList.size();
        List listE0 = cVar.E0(audios);
        m2.j(cVar.I0(), "addAudioList " + listE0.size(), null);
        if (size == size2) {
            arrayList.addAll(listE0);
            if (z16) {
                cVar.notifyItemRangeInserted(size, listE0.size());
                return;
            }
            return;
        }
        arrayList.addAll(listE0);
        if (z16) {
            cVar.notifyItemChanged(size2);
            cVar.notifyItemRangeInserted(size, listE0.size() - 1);
        }
    }

    public final void C0(List audios, boolean z16) {
        o.g(audios, "audios");
        if (audios.isEmpty()) {
            return;
        }
        m2.j(I0(), "addAudioToListTop: " + audios.size(), null);
        List listE0 = E0(audios);
        this.H.addAll(0, listE0);
        if (z16) {
            notifyItemRangeInserted(0, listE0.size());
        }
    }

    public final void D0() {
        if (o.b(this.I, "")) {
            return;
        }
        O0(this.I, x.f16861a);
    }

    public abstract List E0(List list);

    public final int F0(String musicKey) {
        o.g(musicKey, "musicKey");
        int i16 = 0;
        for (Object obj : this.H) {
            int i17 = i16 + 1;
            if (i16 < 0) {
                c0.p();
                throw null;
            }
            c75.c cVar = (c75.c) obj;
            if ((cVar instanceof g) && o.b(((g) cVar).f16837d.a(), musicKey)) {
                return i16;
            }
            i16 = i17;
        }
        return -1;
    }

    public final g G0() {
        Object next;
        Iterator it = this.H.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            c75.c cVar = (c75.c) next;
            if ((cVar instanceof g) && ((g) cVar).f16837d.B) {
                break;
            }
        }
        if (next instanceof g) {
            return (g) next;
        }
        return null;
    }

    public final int H0(int i16) {
        if (i16 < 0) {
            return -1;
        }
        ArrayList arrayList = this.H;
        if (i16 >= arrayList.size()) {
            return -1;
        }
        return ((c75.c) arrayList.get(i16)).h();
    }

    public final String I0() {
        return "MicroMsg.AbsMusicPickerDataItemAdapter[" + hashCode() + ']';
    }

    public final boolean J0() {
        ArrayList arrayList = this.H;
        if ((arrayList instanceof Collection) && arrayList.isEmpty()) {
            return false;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            if (((c75.c) it.next()).h() == 2) {
                return true;
            }
        }
        return false;
    }

    public final void K0(int i16) {
        this.f320255J += i16;
    }

    public final void L0(int i16) {
        m2.j(I0(), "removeAudio: " + i16, null);
        if (i16 >= 0) {
            ArrayList arrayList = this.H;
            if (i16 < arrayList.size()) {
                arrayList.remove(i16);
                notifyItemRemoved(i16);
            }
        }
    }

    public final void M0(String value) {
        o.g(value, "value");
        I0();
        this.I = value;
    }

    public final void N0(List audios) {
        o.g(audios, "audios");
        List listE0 = E0(audios);
        ArrayList arrayList = this.H;
        arrayList.clear();
        arrayList.addAll(listE0);
        notifyDataSetChanged();
    }

    public void O0(String musicKey, u newStatus) {
        o.g(musicKey, "musicKey");
        o.g(newStatus, "newStatus");
        int iF0 = F0(musicKey);
        I0();
        newStatus.toString();
        if (iF0 >= 0) {
            Object obj = this.H.get(iF0);
            g gVar = obj instanceof g ? (g) obj : null;
            if (gVar != null) {
                gVar.f16838e = newStatus;
            }
            notifyItemChanged(iF0, newStatus);
        }
    }
}
