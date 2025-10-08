package gh3;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.CheckBox;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes4.dex */
public class m extends BaseAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final int[] f247179d = {1, 2, 4, 8, 16, 32, 64, 128, 256, 512, 1024, 2048, 4096, 8192};

    /* renamed from: e, reason: collision with root package name */
    public final Context f247180e;

    /* renamed from: f, reason: collision with root package name */
    public int f247181f;

    /* renamed from: g, reason: collision with root package name */
    public final String[] f247182g;

    /* renamed from: h, reason: collision with root package name */
    public int f247183h;

    public m(Context context, int i16) {
        this.f247182g = null;
        int i17 = 0;
        this.f247183h = 0;
        this.f247180e = context;
        this.f247181f = i16;
        this.f247182g = context.getString(R.string.hrk).split(";");
        int i18 = 0;
        while (true) {
            int[] iArr = this.f247179d;
            if (i17 >= iArr.length) {
                this.f247183h = i18;
                return;
            } else {
                if ((iArr[i17] & i16) != 0) {
                    i18++;
                }
                i17++;
            }
        }
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f247182g.length;
    }

    @Override // android.widget.Adapter
    public Object getItem(int i16) {
        return this.f247182g[i16];
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        return i16;
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) {
        View viewInflate;
        l lVar;
        if (view == null) {
            lVar = new l();
            viewInflate = View.inflate(this.f247180e, R.layout.cc8, null);
            lVar.f247177a = (TextView) viewInflate.findViewById(R.id.ljq);
            lVar.f247178b = (CheckBox) viewInflate.findViewById(R.id.ljp);
            viewInflate.setTag(lVar);
        } else {
            viewInflate = view;
            lVar = (l) view.getTag();
        }
        lVar.f247177a.setText(this.f247182g[i16]);
        lVar.f247178b.setChecked((this.f247179d[i16] & this.f247181f) != 0);
        return viewInflate;
    }
}
