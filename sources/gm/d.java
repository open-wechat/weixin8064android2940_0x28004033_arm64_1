package gm;

import android.content.Context;
import android.content.res.TypedArray;
import android.view.ViewGroup;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.chatroom.ui.SelectDateUI;
import com.tencent.mm.chatroom.ui.bc;
import com.tencent.mm.chatroom.ui.yb;
import java.util.Calendar;
import java.util.Collection;
import java.util.HashMap;

/* loaded from: classes12.dex */
public class d extends c2 implements yb {

    /* renamed from: d */
    public final TypedArray f254297d;

    /* renamed from: e */
    public final Context f254298e;

    /* renamed from: f */
    public final a f254299f;

    /* renamed from: g */
    public final Calendar f254300g;

    /* renamed from: h */
    public final b f254301h;

    /* renamed from: i */
    public final Collection f254302i;

    /* renamed from: m */
    public final Integer f254303m;

    /* renamed from: n */
    public final Integer f254304n;

    /* renamed from: o */
    public final boolean f254305o;

    public d(Context context, a aVar, TypedArray typedArray, long j16, Collection collection) {
        this.f254297d = typedArray;
        Calendar calendar = Calendar.getInstance();
        this.f254300g = calendar;
        this.f254304n = Integer.valueOf(typedArray.getInt(15, calendar.get(2) % 12));
        if (-1 != j16) {
            calendar.setTimeInMillis(j16);
        }
        this.f254303m = Integer.valueOf(typedArray.getInt(13, calendar.get(2)));
        this.f254305o = typedArray.getBoolean(16, false);
        this.f254301h = new b();
        this.f254302i = collection;
        this.f254298e = context;
        this.f254299f = aVar;
        if (typedArray.getBoolean(10, false)) {
            v(new km.a(System.currentTimeMillis()));
        }
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        ((SelectDateUI) this.f254299f).getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(jCurrentTimeMillis);
        calendar.get(2);
        int i16 = calendar.get(1);
        calendar.get(5);
        int iIntValue = ((i16 - this.f254300g.get(1)) + 1) * 12;
        Integer num = this.f254303m;
        if (num.intValue() != -1) {
            iIntValue -= num.intValue();
        }
        Integer num2 = this.f254304n;
        return num2.intValue() != -1 ? iIntValue - ((12 - num2.intValue()) - 1) : iIntValue;
    }

    @Override // androidx.recyclerview.widget.c2
    public long getItemId(int i16) {
        return i16;
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(h3 h3Var, int i16) {
        int i17;
        int i18;
        int i19;
        int i26;
        int i27;
        bc bcVar = ((c) h3Var).f254296d;
        HashMap<String, Integer> map = new HashMap<>();
        Integer num = this.f254303m;
        int i28 = i16 % 12;
        int iIntValue = (num.intValue() + i28) % 12;
        Calendar calendar = this.f254300g;
        int iIntValue2 = (i16 / 12) + calendar.get(1) + ((num.intValue() + i28) / 12);
        b bVar = this.f254301h;
        Object obj = bVar.f254294d;
        int i29 = -1;
        if (obj != null) {
            km.a aVar = (km.a) obj;
            i18 = aVar.f291344b;
            i19 = aVar.f291345c;
            i17 = aVar.f291346d;
        } else {
            i17 = -1;
            i18 = -1;
            i19 = -1;
        }
        Object obj2 = bVar.f254295e;
        if (obj2 != null) {
            km.a aVar2 = (km.a) obj2;
            int i36 = aVar2.f291344b;
            i27 = aVar2.f291345c;
            i29 = aVar2.f291346d;
            i26 = i36;
        } else {
            i26 = -1;
            i27 = -1;
        }
        bcVar.P = 6;
        bcVar.requestLayout();
        map.put("selected_begin_year", Integer.valueOf(i17));
        map.put("selected_last_year", Integer.valueOf(i29));
        map.put("selected_begin_month", Integer.valueOf(i19));
        map.put("selected_last_month", Integer.valueOf(i27));
        map.put("selected_begin_day", Integer.valueOf(i18));
        map.put("selected_last_day", Integer.valueOf(i26));
        map.put("year", Integer.valueOf(iIntValue2));
        map.put("month", Integer.valueOf(iIntValue));
        calendar.setFirstDayOfWeek(1);
        map.put("week_start", Integer.valueOf(calendar.getFirstDayOfWeek()));
        bcVar.setMarkDate(this.f254302i);
        bcVar.setMonthParams(map);
        bcVar.invalidate();
    }

    @Override // androidx.recyclerview.widget.c2
    public h3 onCreateViewHolder(ViewGroup viewGroup, int i16) {
        return new c(new bc(this.f254298e, this.f254297d), this);
    }

    public void v(km.a aVar) {
        a aVar2 = this.f254299f;
        ((SelectDateUI) aVar2).L6(aVar);
        boolean z16 = this.f254305o;
        b bVar = this.f254301h;
        if (z16) {
            Object obj = bVar.f254294d;
            if (obj != null && bVar.f254295e == null) {
                bVar.f254295e = aVar;
                if (((km.a) obj).f291345c < aVar.f291345c) {
                    for (int i16 = 0; i16 < (((km.a) bVar.f254294d).f291345c - aVar.f291345c) - 1; i16++) {
                        ((SelectDateUI) aVar2).L6(aVar);
                    }
                }
                aVar2.getClass();
            } else if (bVar.f254295e != null) {
                bVar.f254294d = aVar;
                bVar.f254295e = null;
            } else {
                bVar.f254294d = aVar;
            }
        } else {
            bVar.f254294d = aVar;
        }
        notifyDataSetChanged();
    }
}
