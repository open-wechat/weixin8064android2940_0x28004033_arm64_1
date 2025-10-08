package m10;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.feature.avatar.w;
import java.util.List;
import kotlin.jvm.internal.o;
import rt.z;

/* loaded from: classes.dex */
public final class j extends BaseAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final Context f301939d;

    /* renamed from: e, reason: collision with root package name */
    public final List f301940e;

    /* renamed from: f, reason: collision with root package name */
    public final List f301941f;

    public j(Context mContext, List memberAvatarList, List chatroomMemberList) {
        o.g(mContext, "mContext");
        o.g(memberAvatarList, "memberAvatarList");
        o.g(chatroomMemberList, "chatroomMemberList");
        this.f301939d = mContext;
        this.f301940e = memberAvatarList;
        this.f301941f = chatroomMemberList;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f301941f.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i16) {
        return this.f301941f.get(i16);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        return i16;
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) {
        if (view == null) {
            view = View.inflate(this.f301939d, R.layout.ea6, null);
            view.setTag(new i());
        }
        Object tag = view.getTag();
        o.e(tag, "null cannot be cast to non-null type com.tencent.mm.feature.forward.ui.PreviewProfileUI.ChatroomMemberAdapter.ViewHolder");
        i iVar = (i) tag;
        iVar.f301937a = (ImageView) view.findViewById(R.id.bgw);
        iVar.f301938b = (TextView) view.findViewById(R.id.bgz);
        if (i16 >= 0) {
            List list = this.f301941f;
            if (i16 < list.size()) {
                List list2 = this.f301940e;
                if (i16 < list2.size()) {
                    ImageView imageView = iVar.f301937a;
                    o.d(imageView);
                    imageView.setVisibility(0);
                    TextView textView = iVar.f301938b;
                    o.d(textView);
                    textView.setVisibility(0);
                    ((w) ((z) n0.c(z.class))).aa(iVar.f301937a, (String) list2.get(i16));
                    TextView textView2 = iVar.f301938b;
                    o.d(textView2);
                    textView2.setText((CharSequence) list.get(i16));
                }
            }
        }
        return view;
    }
}
