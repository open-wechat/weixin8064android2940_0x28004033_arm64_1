package l0;

import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes12.dex */
public class m extends BaseAdapter {

    /* renamed from: d */
    public int f294911d = -1;

    /* renamed from: e */
    public final /* synthetic */ n f294912e;

    public m(n nVar) {
        this.f294912e = nVar;
        a();
    }

    public void a() {
        r rVar = this.f294912e.f294916f;
        u uVar = rVar.B;
        if (uVar != null) {
            rVar.i();
            ArrayList arrayList = rVar.f294954p;
            int size = arrayList.size();
            for (int i16 = 0; i16 < size; i16++) {
                if (((u) arrayList.get(i16)) == uVar) {
                    this.f294911d = i16;
                    return;
                }
            }
        }
        this.f294911d = -1;
    }

    @Override // android.widget.Adapter
    /* renamed from: c */
    public u getItem(int i16) {
        n nVar = this.f294912e;
        r rVar = nVar.f294916f;
        rVar.i();
        ArrayList arrayList = rVar.f294954p;
        nVar.getClass();
        int i17 = i16 + 0;
        int i18 = this.f294911d;
        if (i18 >= 0 && i17 >= i18) {
            i17++;
        }
        return (u) arrayList.get(i17);
    }

    @Override // android.widget.Adapter
    public int getCount() {
        n nVar = this.f294912e;
        r rVar = nVar.f294916f;
        rVar.i();
        int size = rVar.f294954p.size();
        nVar.getClass();
        int i16 = size + 0;
        return this.f294911d < 0 ? i16 : i16 - 1;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        return i16;
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) {
        if (view == null) {
            view = this.f294912e.f294915e.inflate(R.layout.au, viewGroup, false);
        }
        ((h0) view).b(getItem(i16), 0);
        return view;
    }

    @Override // android.widget.BaseAdapter
    public void notifyDataSetChanged() {
        a();
        super.notifyDataSetChanged();
    }
}
