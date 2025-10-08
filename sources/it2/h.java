package it2;

import ah0.v;
import com.tencent.mm.plugin.gallery.picker.GalleryPickerFragment;
import di5.p;
import e65.u;
import java.util.LinkedList;
import java.util.regex.Pattern;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes6.dex */
public final class h extends q implements p {

    /* renamed from: d */
    public final /* synthetic */ GalleryPickerFragment f272386d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(GalleryPickerFragment galleryPickerFragment) {
        super(2);
        this.f272386d = galleryPickerFragment;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        LinkedList data = (LinkedList) obj;
        long jLongValue = ((Number) obj2).longValue();
        o.g(data, "data");
        Pattern pattern = v.f3296a;
        v.S(u.d(), new g(data, jLongValue, this.f272386d));
        return f0.f319900a;
    }
}
