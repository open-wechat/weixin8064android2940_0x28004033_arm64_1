package vt4;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.recyclerview.widget.GridLayoutManager;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.emoji.panel.EmojiPanelRecyclerView;
import com.tencent.mm.feature.emoji.api.j6;
import com.tencent.mm.feature.emoji.api.v5;
import com.tencent.mm.feature.emoji.k0;
import com.tencent.mm.feature.emoji.z1;
import com.tencent.mm.pluginsdk.ui.ChatFooterPanel;
import com.tencent.mm.storage.emotion.EmojiInfo;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.o;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import rg0.j1;

/* loaded from: classes10.dex */
public final class g extends RelativeLayout implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final b f386149d;

    /* renamed from: e, reason: collision with root package name */
    public final st4.a f386150e;

    /* renamed from: f, reason: collision with root package name */
    public final a f386151f;

    /* renamed from: g, reason: collision with root package name */
    public final EmojiPanelRecyclerView f386152g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(Context context, b bVar) {
        super(context, null, 0);
        o.g(context, "context");
        this.f386149d = bVar;
        st4.b bVar2 = new st4.b();
        this.f386150e = bVar2;
        a aVar = new a();
        this.f386151f = aVar;
        j1.n().f345592b.a(2999, bVar2);
        setBackgroundColor(context.getResources().getColor(R.color.a9e));
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.f45475co0, (ViewGroup) this, true);
        o.e(viewInflate, "null cannot be cast to non-null type android.widget.RelativeLayout");
        RelativeLayout relativeLayout = (RelativeLayout) viewInflate;
        relativeLayout.findViewById(R.id.bzg).setOnClickListener(this);
        View viewFindViewById = relativeLayout.findViewById(R.id.dbs);
        o.f(viewFindViewById, "findViewById(...)");
        EmojiPanelRecyclerView emojiPanelRecyclerView = (EmojiPanelRecyclerView) viewFindViewById;
        this.f386152g = emojiPanelRecyclerView;
        GridLayoutManager gridLayoutManager = new GridLayoutManager(context, 4);
        gridLayoutManager.B = new c(this, gridLayoutManager);
        emojiPanelRecyclerView.setLayoutManager(gridLayoutManager);
        emojiPanelRecyclerView.setItemViewCacheSize(0);
        emojiPanelRecyclerView.setAdapter(aVar);
        emojiPanelRecyclerView.f(new fq.b(emojiPanelRecyclerView));
        emojiPanelRecyclerView.setScene(1);
        emojiPanelRecyclerView.setEmojiPopupType(3);
        int i16 = ChatFooterPanel.f179466e;
        aVar.f255293f = new tt4.c(1);
    }

    public static final ArrayList a(g gVar, JSONArray jSONArray) throws JSONException {
        gVar.getClass();
        ArrayList arrayList = new ArrayList();
        int length = jSONArray.length();
        for (int i16 = 0; i16 < length; i16++) {
            JSONObject jSONObject = jSONArray.getJSONObject(i16);
            ((k0) ((v5) n0.c(v5.class))).getClass();
            EmojiInfo emojiInfo = new EmojiInfo();
            ((z1) ((j6) n0.c(j6.class))).aa("MicroMsg.SimilarEmoji", jSONObject, emojiInfo);
            arrayList.add(emojiInfo);
        }
        return arrayList;
    }

    public static final List b(g gVar, JSONArray jSONArray) throws JSONException {
        gVar.getClass();
        ArrayList arrayList = new ArrayList();
        int length = jSONArray.length();
        for (int i16 = 0; i16 < length; i16++) {
            JSONObject jSONObject = jSONArray.getJSONObject(i16);
            ((k0) ((v5) n0.c(v5.class))).getClass();
            EmojiInfo emojiInfo = new EmojiInfo();
            ((z1) ((j6) n0.c(j6.class))).aa("MicroMsg.SimilarEmoji", jSONObject, emojiInfo);
            arrayList.add(new dq.g(emojiInfo, 102, null, 0, 12, null));
        }
        return arrayList;
    }

    public final b getDialog() {
        return this.f386149d;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        b bVar;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/search/ui/SimilarEmojiView", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.bzg && (bVar = this.f386149d) != null) {
            bVar.cancel();
        }
        ie0.a.h(this, "com/tencent/mm/search/ui/SimilarEmojiView", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
