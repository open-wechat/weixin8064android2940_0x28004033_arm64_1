package ni3;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.BaseAdapter;
import android.widget.GridView;
import com.tencent.mm.plugin.recordvideo.plugin.doodle.PhotoDoodlePlugin;
import java.util.ArrayList;
import kotlin.jvm.internal.o;
import th3.m;

/* loaded from: classes7.dex */
public final class h extends BaseAdapter {

    /* renamed from: d */
    public final ArrayList f311600d;

    /* renamed from: e */
    public final /* synthetic */ PhotoDoodlePlugin f311601e;

    public h(PhotoDoodlePlugin photoDoodlePlugin, ArrayList resourceArray) {
        o.g(resourceArray, "resourceArray");
        this.f311601e = photoDoodlePlugin;
        this.f311600d = resourceArray;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f311600d.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i16) {
        Object obj = this.f311600d.get(i16);
        o.f(obj, "get(...)");
        return obj;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        return 0L;
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) {
        o.d(viewGroup);
        Context context = viewGroup.getContext();
        o.f(context, "getContext(...)");
        a aVar = new a(context, null, false);
        g gVar = (g) getItem(i16);
        Bitmap bitmap = gVar.f311597a;
        m mVar = m.f364581a;
        if (bitmap == null) {
            aVar.setDrawColor(gVar.f311598b);
            mVar.b(aVar, gVar.f311598b);
        } else {
            o.d(bitmap);
            aVar.setBitmap(bitmap);
            mVar.b(aVar, gVar.f311599c);
        }
        aVar.setType(gVar.f311599c);
        PhotoDoodlePlugin photoDoodlePlugin = this.f311601e;
        aVar.setBgPadding(photoDoodlePlugin.getPaddingDp());
        GridView colorList = photoDoodlePlugin.getColorList();
        int iB = is4.a.b(colorList != null ? colorList.getContext() : null, photoDoodlePlugin.getImageSizeDP());
        aVar.setLayoutParams(new AbsListView.LayoutParams(iB, iB));
        if (aVar.getType() == photoDoodlePlugin.getSelectType()) {
            aVar.setHasSelected(true);
        } else {
            aVar.setHasSelected(false);
        }
        return aVar;
    }
}
