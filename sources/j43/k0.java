package j43;

import android.content.Context;
import android.database.Cursor;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.r9;
import com.tencent.mm.ui.widget.button.WeButton;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import r53.i3;

/* loaded from: classes7.dex */
public class k0 extends r9 {

    /* renamed from: o */
    public final String f276707o;

    /* renamed from: p */
    public short[] f276708p;

    /* renamed from: q */
    public String f276709q;

    /* renamed from: r */
    public int f276710r;

    /* renamed from: s */
    public int f276711s;

    /* renamed from: t */
    public final MMActivity f276712t;

    /* renamed from: u */
    public i0 f276713u;

    /* renamed from: v */
    public final CharSequence f276714v;

    /* renamed from: w */
    public int f276715w;

    /* renamed from: x */
    public final LayoutInflater f276716x;

    /* renamed from: y */
    public final RecyclerView f276717y;

    /* renamed from: z */
    public final Map f276718z;

    public k0(Context context, String str) {
        super(context, new h43.y());
        this.f276709q = "";
        this.f276714v = "";
        this.f276715w = 0;
        this.f276718z = new HashMap();
        this.f276712t = (MMActivity) context;
        new LinkedList();
        Cursor cursorA = h43.k0.da().f259068d.a("SELECT count(*) FROM massendinfo", null, 2);
        int i16 = cursorA.moveToFirst() ? cursorA.getInt(0) : 0;
        cursorA.close();
        this.f276711s = i16;
        this.f276710r = Math.min(i16, 10);
        this.f276707o = str;
        this.f276716x = ad.b(context);
        this.f276717y = new RecyclerView(context, null);
    }

    public static String t(k0 k0Var, String str) {
        k0Var.getClass();
        ArrayList arrayList = new ArrayList();
        if (str != null && !str.equals("")) {
            for (String str2 : str.split(";")) {
                if (!x8.K0(str2) && ((com.tencent.mm.plugin.messenger.foundation.u1) ((i3) rg0.j1.s(i3.class))).fa().h(str2)) {
                    arrayList.add(str2);
                }
            }
            int size = arrayList.size();
            k0Var.f276715w = size;
            if (size > 0) {
                return x8.c1(arrayList, ";");
            }
            str = null;
        }
        return str;
    }

    @Override // com.tencent.mm.ui.r9
    public Object d(Object obj, Cursor cursor) {
        h43.y yVar = (h43.y) obj;
        if (yVar == null) {
            yVar = new h43.y();
        }
        yVar.b(cursor);
        return yVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:397:0x0145, code lost:
    
        if (((j43.j0) r20.getTag()).f276704k != 6) goto L400;
     */
    /* JADX WARN: Removed duplicated region for block: B:425:0x02f9  */
    /* JADX WARN: Removed duplicated region for block: B:426:0x030b  */
    /* JADX WARN: Removed duplicated region for block: B:429:0x0319  */
    /* JADX WARN: Removed duplicated region for block: B:471:0x03fd  */
    /* JADX WARN: Removed duplicated region for block: B:474:0x041a  */
    /* JADX WARN: Removed duplicated region for block: B:475:0x041c  */
    /* JADX WARN: Removed duplicated region for block: B:478:0x0422  */
    /* JADX WARN: Removed duplicated region for block: B:479:0x043b  */
    /* JADX WARN: Removed duplicated region for block: B:547:0x05aa  */
    /* JADX WARN: Removed duplicated region for block: B:595:0x06d8  */
    /* JADX WARN: Removed duplicated region for block: B:598:0x06f8  */
    /* JADX WARN: Removed duplicated region for block: B:599:0x06fa  */
    /* JADX WARN: Removed duplicated region for block: B:601:0x070c  */
    /* JADX WARN: Removed duplicated region for block: B:603:0x070f  */
    /* JADX WARN: Removed duplicated region for block: B:668:0x095f  */
    /* JADX WARN: Removed duplicated region for block: B:671:0x09b6  */
    /* JADX WARN: Removed duplicated region for block: B:690:0x0a22  */
    @Override // android.widget.Adapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.view.View getView(int r19, android.view.View r20, android.view.ViewGroup r21) throws java.lang.IllegalAccessException, android.content.res.Resources.NotFoundException, java.lang.NoSuchMethodException, java.lang.SecurityException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
        /*
            Method dump skipped, instructions count: 2662
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: j43.k0.getView(int, android.view.View, android.view.ViewGroup):android.view.View");
    }

    @Override // com.tencent.mm.ui.r9
    public void o() {
        q();
    }

    @Override // com.tencent.mm.ui.r9
    public void q() {
        Cursor cursorA = h43.k0.da().f259068d.a("SELECT count(*) FROM massendinfo", null, 2);
        int i16 = cursorA.moveToFirst() ? cursorA.getInt(0) : 0;
        cursorA.close();
        this.f276711s = i16;
        String str = this.f276707o;
        h43.y yVarS0 = x8.K0(str) ? null : h43.k0.da().s0(str);
        if (yVarS0 != null) {
            int iG0 = h43.k0.da().G0(yVarS0.f259049f);
            s(h43.k0.da().t0(Math.max(iG0, this.f276710r)));
            this.f276710r = Math.max(Math.max(iG0, this.f276710r), this.f276711s);
        } else {
            this.f276710r = Math.max(this.f276710r, 10);
            s(h43.k0.da().t0(this.f276710r));
        }
        int count = getCount();
        if (count > 0) {
            this.f276708p = new short[count];
        }
        notifyDataSetChanged();
    }

    public final View u(View view, int i16, h43.y yVar) {
        j0 j0Var = new j0();
        if (view != null && ((j0) view.getTag()).f276704k == 1) {
            return view;
        }
        View viewInflate = this.f276716x.inflate(R.layout.bx1, (ViewGroup) null);
        j0Var.f276694a = (TextView) viewInflate.findViewById(R.id.jcj);
        j0Var.f276695b = (TextView) viewInflate.findViewById(R.id.jcm);
        j0Var.f276696c = (TextView) viewInflate.findViewById(R.id.jcn);
        j0Var.f276699f = (WeButton) viewInflate.findViewById(R.id.jch);
        j0Var.f276702i = (TextView) viewInflate.findViewById(R.id.jcs);
        j0Var.f276701h = viewInflate.findViewById(R.id.jci);
        j0Var.f276704k = (short) 1;
        viewInflate.setTag(j0Var);
        return viewInflate;
    }
}
