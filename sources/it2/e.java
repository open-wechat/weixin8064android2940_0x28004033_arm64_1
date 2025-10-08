package it2;

import com.tencent.mm.plugin.gallery.picker.GalleryPickerFragment;
import com.tencent.mm.sdk.platformtools.m2;
import di5.l;
import java.util.List;
import kotlin.jvm.internal.q;

/* loaded from: classes6.dex */
public final class e extends q implements l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f272379d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ List f272380e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ GalleryPickerFragment f272381f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(long j16, List list, GalleryPickerFragment galleryPickerFragment) {
        super(1);
        this.f272379d = j16;
        this.f272380e = list;
        this.f272381f = galleryPickerFragment;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        m2.j("MicroMsg.GalleryPickerFragment", "load cost=" + this.f272379d + "ms size=" + this.f272380e.size(), null);
        int i16 = GalleryPickerFragment.f130066h;
        this.f272381f.getClass();
        throw null;
    }
}
