package ww3;

import android.content.Context;
import android.text.format.Time;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.feature.avatar.w;
import com.tencent.mm.plugin.luckymoney.model.z4;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.d3;
import com.tencent.mm.wallet_core.ui.r1;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.List;
import qp4.s;
import r53.i3;
import rg0.j1;
import rt.z;
import wq4.dm3;
import wq4.nh5;

/* loaded from: classes4.dex */
public class i extends BaseAdapter {

    /* renamed from: d */
    public List f417797d = new ArrayList();

    /* renamed from: e */
    public final Context f417798e;

    /* renamed from: f */
    public final LayoutInflater f417799f;

    public i(Context context) {
        this.f417798e = context;
        this.f417799f = LayoutInflater.from(context);
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f417797d.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i16) {
        return (e13.a) this.f417797d.get(i16);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        return 0L;
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) {
        h hVar;
        View viewInflate;
        String string;
        if (view == null) {
            viewInflate = this.f417799f.inflate(R.layout.csf, viewGroup, false);
            hVar = new h(this);
            hVar.f417792a = (ImageView) viewInflate.findViewById(R.id.j6l);
            hVar.f417793b = (TextView) viewInflate.findViewById(R.id.j6p);
            hVar.f417794c = (TextView) viewInflate.findViewById(R.id.j6q);
            hVar.f417795d = (TextView) viewInflate.findViewById(R.id.j6j);
            hVar.f417796e = (TextView) viewInflate.findViewById(R.id.j6n);
            viewInflate.setTag(hVar);
        } else {
            hVar = (h) view.getTag();
            viewInflate = view;
        }
        e13.a aVar = (e13.a) this.f417797d.get(i16);
        j1.i();
        d3 d3VarN = ((u1) ((i3) j1.s(i3.class))).fa().n(aVar.f217704a, true);
        String str = aVar.f217704a;
        if (str != null) {
            ((w) ((z) n0.c(z.class))).ga(hVar.f417792a, aVar.f217704a);
        } else {
            m2.e("SnsLuckyMoneyReceivedRecordListAdapter", "the contact is null,by username:%s", str);
        }
        TextView textView = hVar.f417794c;
        long j16 = aVar.f217705b * 1000;
        GregorianCalendar gregorianCalendar = new GregorianCalendar();
        Context context = this.f417798e;
        if (j16 < 3600000) {
            string = "";
        } else {
            long timeInMillis = j16 - new GregorianCalendar(gregorianCalendar.get(1), gregorianCalendar.get(2), gregorianCalendar.get(5)).getTimeInMillis();
            if (timeInMillis <= 0 || timeInMillis > 86400000) {
                Time time = new Time();
                time.set(j16);
                string = s.a(context.getString(R.string.fc5, " "), time).toString();
            } else {
                string = new SimpleDateFormat("HH:mm").format(new Date(j16));
            }
        }
        textView.setText(string);
        hVar.f417794c.setVisibility(0);
        if (d3VarN != null) {
            z4.E(context, hVar.f417793b, d3VarN.l2());
        } else {
            m2.e("SnsLuckyMoneyReceivedRecordListAdapter", "the contact is null,by username:%s", aVar.f217704a);
        }
        dm3 dm3Var = new dm3();
        try {
            nh5 nh5Var = aVar.f217706c;
            if (nh5Var == null || nh5Var.f405658d <= 0) {
                hVar.f417795d.setVisibility(8);
                hVar.f417796e.setVisibility(0);
            } else {
                dm3Var.parseFrom(yy0.j1.d(nh5Var));
                long j17 = dm3Var.f397436d;
                if (j17 > 0) {
                    hVar.f417795d.setText(context.getString(R.string.gna, r1.o(j17 / 100.0d)));
                    hVar.f417796e.setVisibility(8);
                } else {
                    hVar.f417795d.setVisibility(8);
                    hVar.f417796e.setVisibility(0);
                }
            }
        } catch (Exception e16) {
            m2.e("SnsLuckyMoneyReceivedRecordListAdapter", e16.getMessage() + "hbBuffer is error", null);
            hVar.f417795d.setVisibility(8);
            hVar.f417796e.setVisibility(8);
            hVar.f417792a.setVisibility(8);
            hVar.f417793b.setVisibility(8);
            hVar.f417794c.setVisibility(8);
        }
        return viewInflate;
    }
}
