package qx1;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem;
import com.tencent.mm.pointers.PInt;
import com.tencent.mm.protocal.protobuf.SnsObject;
import com.tencent.mm.protocal.protobuf.TimeLineObject;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes2.dex */
public final class d implements c {

    /* renamed from: a, reason: collision with root package name */
    public final Class f340854a;

    /* renamed from: b, reason: collision with root package name */
    public final Field f340855b;

    /* renamed from: c, reason: collision with root package name */
    public final Field f340856c;

    /* renamed from: d, reason: collision with root package name */
    public final Field f340857d;

    /* renamed from: e, reason: collision with root package name */
    public final Field f340858e;

    /* renamed from: f, reason: collision with root package name */
    public final Field f340859f;

    /* renamed from: g, reason: collision with root package name */
    public final Field f340860g;

    /* renamed from: h, reason: collision with root package name */
    public final Field f340861h;

    /* renamed from: i, reason: collision with root package name */
    public final Field f340862i;

    public d() throws NoSuchFieldException, SecurityException {
        try {
            this.f340854a = BaseTimeLineItem.BaseViewHolder.class;
            Field declaredField = BaseTimeLineItem.BaseViewHolder.class.getDeclaredField("timeLineObject");
            this.f340855b = declaredField;
            declaredField.setAccessible(true);
            Field declaredField2 = BaseTimeLineItem.BaseViewHolder.class.getDeclaredField("isAd");
            this.f340857d = declaredField2;
            declaredField2.setAccessible(true);
            int i16 = TimeLineObject.f181720d;
            Field declaredField3 = TimeLineObject.class.getDeclaredField("Id");
            this.f340856c = declaredField3;
            declaredField3.setAccessible(true);
            Field declaredField4 = BaseTimeLineItem.BaseViewHolder.class.getDeclaredField("snsobj");
            this.f340858e = declaredField4;
            declaredField4.setAccessible(true);
            int i17 = SnsObject.f181719d;
            Field declaredField5 = SnsObject.class.getDeclaredField("CommentUserList");
            this.f340860g = declaredField5;
            declaredField5.setAccessible(true);
            Field declaredField6 = SnsObject.class.getDeclaredField("LikeCount");
            this.f340859f = declaredField6;
            declaredField6.setAccessible(true);
            Field declaredField7 = SnsObject.class.getDeclaredField("Username");
            this.f340861h = declaredField7;
            declaredField7.setAccessible(true);
            Field declaredField8 = SnsObject.class.getDeclaredField("Nickname");
            this.f340862i = declaredField8;
            declaredField8.setAccessible(true);
        } catch (Exception unused) {
        }
    }

    @Override // qx1.c
    public String a(View view, int i16) {
        Object obj;
        Object tag = view.getTag();
        if (tag == null) {
            return null;
        }
        try {
            Field field = this.f340858e;
            if (field == null || (obj = field.get(tag)) == null) {
                return null;
            }
            return (String) this.f340861h.get(obj);
        } catch (Exception e16) {
            m2.n("HABBYGE-MALI.SnsFeedParamCatcher", e16, "get feed info error!", new Object[0]);
            return null;
        }
    }

    @Override // qx1.c
    public int b(View view, PInt pInt) {
        Object tag = view.getTag(R.id.n8b);
        if (!(tag instanceof Integer)) {
            return 0;
        }
        pInt.value = ((Integer) tag).intValue();
        return 0;
    }

    @Override // qx1.c
    public boolean c(View view, int i16) {
        Object tag = view.getTag();
        if (tag == null) {
            return false;
        }
        try {
            if (this.f340854a.isInstance(tag)) {
                return ((Boolean) this.f340857d.get(tag)).booleanValue();
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // qx1.c
    public String d(int i16) {
        return null;
    }

    @Override // qx1.c
    public String e(View view, int i16) throws IllegalAccessException, IllegalArgumentException {
        Object tag = view.getTag();
        if (tag == null) {
            return null;
        }
        try {
            if (!this.f340854a.isInstance(tag)) {
                return null;
            }
            Object obj = this.f340855b.get(tag);
            if (obj == null) {
                return null;
            }
            try {
                return (String) this.f340856c.get(obj);
            } catch (Exception e16) {
                m2.n("HABBYGE-MALI.SnsFeedParamCatcher", e16, "getFeedParams.feedId: ", new Object[0]);
                return null;
            }
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // qx1.c
    public String f(View view, int i16) {
        Object obj;
        Object tag = view.getTag();
        if (tag == null) {
            return null;
        }
        try {
            Field field = this.f340858e;
            if (field == null || (obj = field.get(tag)) == null) {
                return null;
            }
            return (String) this.f340862i.get(obj);
        } catch (Exception e16) {
            m2.n("HABBYGE-MALI.SnsFeedParamCatcher", e16, "get feed info error!", new Object[0]);
            return null;
        }
    }

    @Override // qx1.c
    public void g(View view, PInt pInt, PInt pInt2, int i16) throws IllegalAccessException, IllegalArgumentException {
        int iIntValue;
        int size;
        Field field;
        LinkedList linkedList;
        int i17 = 0;
        pInt.value = 0;
        pInt2.value = 0;
        Object tag = view.getTag();
        if (tag == null) {
            return;
        }
        try {
            field = this.f340858e;
        } catch (Exception e16) {
            e = e16;
            iIntValue = 0;
        }
        if (field == null) {
            return;
        }
        Object obj = field.get(tag);
        if (obj == null) {
            size = 0;
            pInt.value = i17;
            pInt2.value = size;
        }
        iIntValue = ((Integer) this.f340859f.get(obj)).intValue();
        try {
            linkedList = (LinkedList) this.f340860g.get(obj);
        } catch (Exception e17) {
            e = e17;
            m2.n("HABBYGE-MALI.SnsFeedParamCatcher", e, "get feed info error!", new Object[0]);
            i17 = iIntValue;
            pInt.value = i17;
            pInt2.value = size;
        }
        size = linkedList != null ? linkedList.size() : 0;
        i17 = iIntValue;
        pInt.value = i17;
        pInt2.value = size;
    }

    @Override // qx1.c
    public void setRecyclerView(RecyclerView recyclerView) {
    }
}
