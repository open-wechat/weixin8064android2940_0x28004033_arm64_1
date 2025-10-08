package com.tencent.mm.plugin.finder.model;

import ah0.v;
import android.content.Context;
import android.content.res.Resources;
import android.util.Size;
import androidx.appcompat.app.AppCompatActivity;
import androidx.exifinterface.media.ExifInterface;
import b32.s1;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.model.internal.r0;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.l30;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.protobuf.g;
import com.tencent.mm.protocal.protobuf.FinderCommentInfo;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.protocal.protobuf.FinderObjectDesc;
import com.tencent.mm.sdk.platformtools.m2;
import d05.z;
import dz0.w6;
import j42.b0;
import j42.i0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import nt0.kc;
import org.json.JSONObject;
import pp2.f5;
import pp2.k9;
import pp2.o6;
import sf2.b;
import sf2.c;
import sf2.d;
import sf2.e;
import sf2.f;
import sf2.j5;
import wq4.au0;
import wq4.bb2;
import wq4.bd2;
import wq4.f1;
import wq4.io2;
import wq4.rg2;

@Metadata(d1 = {"\u0000\u00a0\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0010\t\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000e\n\u0002\b/\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\t\b&\u0018\u00002\u00020\u00012\u00020\u0002:\n\u00da\u0001\u00e1\u0001\u00e8\u0001\u00ff\u0001\u0080\u0002R\"\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR$\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\"\u0010\u0012\u001a\u00020\u00118\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\"\u0010\u0018\u001a\u00020\u00118\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0018\u0010\u0013\u001a\u0004\b\u0019\u0010\u0015\"\u0004\b\u001a\u0010\u0017R\"\u0010\u001b\u001a\u00020\u00118\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u001b\u0010\u0013\u001a\u0004\b\u001c\u0010\u0015\"\u0004\b\u001d\u0010\u0017R\"\u0010\u001e\u001a\u00020\u00118\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u001e\u0010\u0013\u001a\u0004\b\u001f\u0010\u0015\"\u0004\b \u0010\u0017R\"\u0010\"\u001a\u00020!8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\"\u0010(\u001a\u00020!8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b(\u0010#\u001a\u0004\b)\u0010%\"\u0004\b*\u0010'R(\u0010-\u001a\b\u0012\u0004\u0012\u00020,0+8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u00102R$\u00104\u001a\u0004\u0018\u0001038\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109R$\u0010;\u001a\u0004\u0018\u00010:8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b;\u0010<\u001a\u0004\b#\u0010=\"\u0004\b>\u0010?R\"\u0010@\u001a\u00020\u00118\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b@\u0010\u0013\u001a\u0004\bA\u0010\u0015\"\u0004\bB\u0010\u0017R\"\u0010C\u001a\u00020\u00118\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\bC\u0010\u0013\u001a\u0004\bD\u0010\u0015\"\u0004\bE\u0010\u0017R\"\u0010F\u001a\u00020\u00118\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\bF\u0010\u0013\u001a\u0004\bG\u0010\u0015\"\u0004\bH\u0010\u0017R$\u0010J\u001a\u0004\u0018\u00010I8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\bJ\u0010K\u001a\u0004\bL\u0010M\"\u0004\bN\u0010OR$\u0010Q\u001a\u0004\u0018\u00010P8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\bQ\u0010R\u001a\u0004\bS\u0010T\"\u0004\bU\u0010VR\"\u0010W\u001a\u00020!8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\bW\u0010#\u001a\u0004\bX\u0010%\"\u0004\bY\u0010'R\u0019\u0010[\u001a\u0004\u0018\u00010Z8\u0006\u00a2\u0006\f\n\u0004\b[\u0010\\\u001a\u0004\b]\u0010^R\"\u0010_\u001a\u00020\u00118\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b_\u0010\u0013\u001a\u0004\b`\u0010\u0015\"\u0004\ba\u0010\u0017R\"\u0010b\u001a\u00020!8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\bb\u0010#\u001a\u0004\bc\u0010%\"\u0004\bd\u0010'R\"\u0010f\u001a\u00020e8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\bf\u0010g\u001a\u0004\bh\u0010i\"\u0004\bj\u0010kR\"\u0010l\u001a\u00020\u00118\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\bl\u0010\u0013\u001a\u0004\bm\u0010\u0015\"\u0004\bn\u0010\u0017R\"\u0010o\u001a\u00020\u00118\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\bo\u0010\u0013\u001a\u0004\bp\u0010\u0015\"\u0004\bq\u0010\u0017R\"\u0010r\u001a\u00020\u00118\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\br\u0010\u0013\u001a\u0004\bs\u0010\u0015\"\u0004\bt\u0010\u0017R\"\u0010u\u001a\u00020!8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\bu\u0010#\u001a\u0004\bv\u0010%\"\u0004\bw\u0010'R\"\u0010x\u001a\u00020\u00118\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\bx\u0010\u0013\u001a\u0004\by\u0010\u0015\"\u0004\bz\u0010\u0017R\"\u0010{\u001a\u00020\u00118\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b{\u0010\u0013\u001a\u0004\b|\u0010\u0015\"\u0004\b}\u0010\u0017R#\u0010~\u001a\u00020\u00118\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0013\n\u0004\b~\u0010\u0013\u001a\u0004\b\u007f\u0010\u0015\"\u0005\b\u0080\u0001\u0010\u0017R&\u0010\u0081\u0001\u001a\u00020!8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0015\n\u0005\b\u0081\u0001\u0010#\u001a\u0005\b\u0082\u0001\u0010%\"\u0005\b\u0083\u0001\u0010'R)\u0010\u0085\u0001\u001a\u00030\u0084\u00018\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0017\n\u0005\b\u0085\u0001\u0010G\u001a\u0006\b\u0086\u0001\u0010\u0087\u0001\"\u0006\b\u0088\u0001\u0010\u0089\u0001R\u001a\u0010\u008a\u0001\u001a\u00020\u00118\u0006\u00a2\u0006\u000e\n\u0005\b\u008a\u0001\u0010\u0013\u001a\u0005\b\u008b\u0001\u0010\u0015R/\u0010\u008d\u0001\u001a\u00020\u00112\u0007\u0010\u008c\u0001\u001a\u00020\u00118\u0006@FX\u0086\u000e\u00a2\u0006\u0015\n\u0005\b\u008d\u0001\u0010\u0013\u001a\u0005\b\u008e\u0001\u0010\u0015\"\u0005\b\u008f\u0001\u0010\u0017R&\u0010\u0090\u0001\u001a\u00020\u00118\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0015\n\u0005\b\u0090\u0001\u0010\u0013\u001a\u0005\b\u0091\u0001\u0010\u0015\"\u0005\b\u0092\u0001\u0010\u0017R&\u0010\u0093\u0001\u001a\u00020!8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0015\n\u0005\b\u0093\u0001\u0010#\u001a\u0005\b\u0094\u0001\u0010%\"\u0005\b\u0095\u0001\u0010'R\u001d\u0010\u0097\u0001\u001a\u00030\u0096\u00018\u0006\u00a2\u0006\u0010\n\u0006\b\u0097\u0001\u0010\u0098\u0001\u001a\u0006\b\u0099\u0001\u0010\u009a\u0001R&\u0010\u009b\u0001\u001a\u00020\u00118\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0015\n\u0005\b\u009b\u0001\u0010\u0013\u001a\u0005\b\u009c\u0001\u0010\u0015\"\u0005\b\u009d\u0001\u0010\u0017R&\u0010\u009e\u0001\u001a\u00020\u00118\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0015\n\u0005\b\u009e\u0001\u0010\u0013\u001a\u0005\b\u009f\u0001\u0010\u0015\"\u0005\b\u00a0\u0001\u0010\u0017R&\u0010\u00a1\u0001\u001a\u00020\u00118\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0015\n\u0005\b\u00a1\u0001\u0010\u0013\u001a\u0005\b\u00a2\u0001\u0010\u0015\"\u0005\b\u00a3\u0001\u0010\u0017R&\u0010\u00a4\u0001\u001a\u00020\u00118\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0015\n\u0005\b\u00a4\u0001\u0010\u0013\u001a\u0005\b\u00a5\u0001\u0010\u0015\"\u0005\b\u00a6\u0001\u0010\u0017R)\u0010\u00a7\u0001\u001a\u00030\u0084\u00018\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0017\n\u0005\b\u00a7\u0001\u0010G\u001a\u0006\b\u00a8\u0001\u0010\u0087\u0001\"\u0006\b\u00a9\u0001\u0010\u0089\u0001R*\u0010\u00ab\u0001\u001a\u00030\u00aa\u00018\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0018\n\u0006\b\u00ab\u0001\u0010\u00ac\u0001\u001a\u0006\b\u00ad\u0001\u0010\u00ae\u0001\"\u0006\b\u00af\u0001\u0010\u00b0\u0001R&\u0010\u00b1\u0001\u001a\u00020\u00118\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0015\n\u0005\b\u00b1\u0001\u0010\u0013\u001a\u0005\b\u00b2\u0001\u0010\u0015\"\u0005\b\u00b3\u0001\u0010\u0017R&\u0010\u00b4\u0001\u001a\u00020\u00118\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0015\n\u0005\b\u00b4\u0001\u0010\u0013\u001a\u0005\b\u00b5\u0001\u0010\u0015\"\u0005\b\u00b6\u0001\u0010\u0017R&\u0010\u00b7\u0001\u001a\u00020\u00118\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0015\n\u0005\b\u00b7\u0001\u0010\u0013\u001a\u0005\b\u00b8\u0001\u0010\u0015\"\u0005\b\u00b9\u0001\u0010\u0017R&\u0010\u00ba\u0001\u001a\u00020\u00118\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0015\n\u0005\b\u00ba\u0001\u0010\u0013\u001a\u0005\b\u00bb\u0001\u0010\u0015\"\u0005\b\u00bc\u0001\u0010\u0017R&\u0010\u00bd\u0001\u001a\u00020\u00118\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0015\n\u0005\b\u00bd\u0001\u0010\u0013\u001a\u0005\b\u00be\u0001\u0010\u0015\"\u0005\b\u00bf\u0001\u0010\u0017R&\u0010\u00c0\u0001\u001a\u00020!8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0015\n\u0005\b\u00c0\u0001\u0010#\u001a\u0005\b\u00c1\u0001\u0010%\"\u0005\b\u00c2\u0001\u0010'R&\u0010\u00c3\u0001\u001a\u00020\u00118\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0015\n\u0005\b\u00c3\u0001\u0010\u0013\u001a\u0005\b\u00c4\u0001\u0010\u0015\"\u0005\b\u00c5\u0001\u0010\u0017R&\u0010\u00c6\u0001\u001a\u00020\u00118\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0015\n\u0005\b\u00c6\u0001\u0010\u0013\u001a\u0005\b\u00c7\u0001\u0010\u0015\"\u0005\b\u00c8\u0001\u0010\u0017R&\u0010\u00c9\u0001\u001a\u00020\u00118\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0015\n\u0005\b\u00c9\u0001\u0010\u0013\u001a\u0005\b\u00ca\u0001\u0010\u0015\"\u0005\b\u00cb\u0001\u0010\u0017R&\u0010\u00cc\u0001\u001a\u00020\u00118\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0015\n\u0005\b\u00cc\u0001\u0010\u0013\u001a\u0005\b\u00cd\u0001\u0010\u0015\"\u0005\b\u00ce\u0001\u0010\u0017R&\u0010\u00cf\u0001\u001a\u00020\u00118\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0015\n\u0005\b\u00cf\u0001\u0010\u0013\u001a\u0005\b\u00d0\u0001\u0010\u0015\"\u0005\b\u00d1\u0001\u0010\u0017R&\u0010\u00d2\u0001\u001a\u00020\u00118\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0015\n\u0005\b\u00d2\u0001\u0010\u0013\u001a\u0005\b\u00d3\u0001\u0010\u0015\"\u0005\b\u00d4\u0001\u0010\u0017R&\u0010\u00d5\u0001\u001a\u00020\u00118\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0015\n\u0005\b\u00d5\u0001\u0010\u0013\u001a\u0005\b\u00d6\u0001\u0010\u0015\"\u0005\b\u00d7\u0001\u0010\u0017R%\u0010\u00d8\u0001\u001a\u00020\u00118\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0014\n\u0005\b\u00d8\u0001\u0010\u0013\u001a\u0004\b\u0013\u0010\u0015\"\u0005\b\u00d9\u0001\u0010\u0017R,\u0010\u00db\u0001\u001a\u0005\u0018\u00010\u00da\u00018\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0018\n\u0006\b\u00db\u0001\u0010\u00dc\u0001\u001a\u0006\b\u00dd\u0001\u0010\u00de\u0001\"\u0006\b\u00df\u0001\u0010\u00e0\u0001R*\u0010\u00e2\u0001\u001a\u00030\u00e1\u00018\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0018\n\u0006\b\u00e2\u0001\u0010\u00e3\u0001\u001a\u0006\b\u00e4\u0001\u0010\u00e5\u0001\"\u0006\b\u00e6\u0001\u0010\u00e7\u0001R*\u0010\u00e9\u0001\u001a\u00030\u00e8\u00018\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0018\n\u0006\b\u00e9\u0001\u0010\u00ea\u0001\u001a\u0006\b\u00eb\u0001\u0010\u00ec\u0001\"\u0006\b\u00ed\u0001\u0010\u00ee\u0001R&\u0010\u00ef\u0001\u001a\u00020\u00118\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0015\n\u0005\b\u00ef\u0001\u0010\u0013\u001a\u0005\b\u00f0\u0001\u0010\u0015\"\u0005\b\u00f1\u0001\u0010\u0017R&\u0010\u00f2\u0001\u001a\u00020\u00118\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0015\n\u0005\b\u00f2\u0001\u0010\u0013\u001a\u0005\b\u00f3\u0001\u0010\u0015\"\u0005\b\u00f4\u0001\u0010\u0017R&\u0010\u00f5\u0001\u001a\u00020\u00118\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0015\n\u0005\b\u00f5\u0001\u0010\u0013\u001a\u0005\b\u00f6\u0001\u0010\u0015\"\u0005\b\u00f7\u0001\u0010\u0017R,\u0010\u00f9\u0001\u001a\u0005\u0018\u00010\u00f8\u00018\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0018\n\u0006\b\u00f9\u0001\u0010\u00fa\u0001\u001a\u0006\b\u00fb\u0001\u0010\u00fc\u0001\"\u0006\b\u00fd\u0001\u0010\u00fe\u0001\u00a8\u0006\u0081\u0002"}, d2 = {"Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;", "Lsf2/j5;", "", "Lcom/tencent/mm/plugin/finder/storage/FinderItem;", "feedObject", "Lcom/tencent/mm/plugin/finder/storage/FinderItem;", "y", "()Lcom/tencent/mm/plugin/finder/storage/FinderItem;", "W0", "(Lcom/tencent/mm/plugin/finder/storage/FinderItem;)V", "Lb32/s1;", "contact", "Lb32/s1;", "q", "()Lb32/s1;", "P0", "(Lb32/s1;)V", "", "showLikeTips", "Z", "e0", "()Z", "D1", "(Z)V", "showCommentEdu", "d0", "B1", "isNeedShowMulIconRecommendLayout", "t0", "o1", "showShareSns", "g0", "F1", "", "msgEventFriendLikeCount", "I", "L", "()I", "setMsgEventFriendLikeCount", "(I)V", "msgEventIncCount", "M", "setMsgEventIncCount", "", "Lcom/tencent/mm/protocal/protobuf/FinderCommentInfo;", "msgEventLikeList", "Ljava/util/List;", "O", "()Ljava/util/List;", "setMsgEventLikeList", "(Ljava/util/List;)V", "Lcom/tencent/mm/plugin/finder/storage/l30;", "attachFavInfo", "Lcom/tencent/mm/plugin/finder/storage/l30;", "getAttachFavInfo", "()Lcom/tencent/mm/plugin/finder/storage/l30;", "setAttachFavInfo", "(Lcom/tencent/mm/plugin/finder/storage/l30;)V", "Lcom/tencent/mm/protobuf/g;", "likeBuffer", "Lcom/tencent/mm/protobuf/g;", "()Lcom/tencent/mm/protobuf/g;", "setLikeBuffer", "(Lcom/tencent/mm/protobuf/g;)V", "isOriginFeed", "u0", "q1", "isPreview", "x0", "setPreview", "markRead", "J", "i1", "Lwq4/rg2;", "poiFocusInfo", "Lwq4/rg2;", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "()Lwq4/rg2;", "r1", "(Lwq4/rg2;)V", "Lwq4/io2;", "streamDivider", "Lwq4/io2;", "h0", "()Lwq4/io2;", "G1", "(Lwq4/io2;)V", "isShowGuideTips", "E0", "C1", "Lwq4/bb2;", "musicInfo", "Lwq4/bb2;", "P", "()Lwq4/bb2;", "isDeepEnjoy", "l0", "T0", "moreActionPanelActionType", "K", "j1", "Lpp2/o6;", "feedTipsStatus", "Lpp2/o6;", "z", "()Lpp2/o6;", "setFeedTipsStatus", "(Lpp2/o6;)V", "hasShowFollowAnim", "G", "d1", "isFinishPostSoon", "m0", "X0", "isHasShowGuideHot", "n0", "e1", "currentFocusPos", "t", "R0", "currentUsed", "u", "S0", "ignoreLongTerm", "H", "g1", "isHistoryFeed", "o0", "f1", "enhanceFromEventType", "w", "U0", "", "enhanceFromFeedId", "x", "()J", "V0", "(J)V", "isInitLiked", "p0", "value", "hasExposed", "D", "a1", "needToPreload", "U", "p1", "positionType", ExifInterface.LONGITUDE_WEST, "s1", "Lorg/json/JSONObject;", "udfKv", "Lorg/json/JSONObject;", "i0", "()Lorg/json/JSONObject;", "isLastExposeCacheFeed", "r0", "h1", "isUnReadCacheFeed", "H0", "I1", "isRedDotPreloadFeed", "B0", "z1", "isRecentPost", "z0", "y1", "autoShowProductId", "m", "L0", "", "productExtra", "Ljava/lang/String;", "X", "()Ljava/lang/String;", "t1", "(Ljava/lang/String;)V", "isBackupFeed", "j0", "M0", "isUnReadBackupFeed", "G0", "H1", "isProfileAdFeed", "y0", "u1", "forceMemberPreviewMode", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "Y0", "showMemberScroll", "f0", "E1", "readType", "a0", "x1", "hasShowAccountUpdateInfo", "F", "c1", "needShowAnchor", ExifInterface.LATITUDE_SOUTH, "m1", "needShowAnchorTips", ExifInterface.GPS_DIRECTION_TRUE, "n1", "hasSeekToAnchor", ExifInterface.LONGITUDE_EAST, "b1", "progressAnchorShown", "Y", "v1", "nativeDramaStartUnlockCountDownFinish", "Q", "k1", "nativeDramaUnlockCountDownFinish", "R", "l1", "promotionMute", "w1", "Lsf2/b;", "adCardState", "Lsf2/b;", "k", "()Lsf2/b;", "K0", "(Lsf2/b;)V", "Lsf2/c;", "currentCarouselItemType", "Lsf2/c;", "s", "()Lsf2/c;", "Q0", "(Lsf2/c;)V", "Lsf2/d;", "contextInStream", "Lsf2/d;", "r", "()Lsf2/d;", "setContextInStream", "(Lsf2/d;)V", "blink", "o", "N0", "hasBlink", "C", "Z0", "isBlinking", "k0", "O0", "Landroid/util/Size;", "resizedWidthHeight", "Landroid/util/Size;", "b0", "()Landroid/util/Size;", "A1", "(Landroid/util/Size;)V", "sf2/e", "sf2/f", "plugin-finder-base_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public abstract class BaseFinderFeed implements j5 {
    private b adCardState;
    private l30 attachFavInfo;
    private long autoShowProductId;
    private boolean blink;
    private s1 contact;
    private d contextInStream;
    private c currentCarouselItemType;
    private int currentFocusPos;
    private boolean currentUsed;
    private int enhanceFromEventType;
    private long enhanceFromFeedId;
    private FinderItem feedObject;
    private o6 feedTipsStatus;
    private boolean forceMemberPreviewMode;
    private boolean hasBlink;
    private boolean hasExposed;
    private boolean hasSeekToAnchor;
    private boolean hasShowAccountUpdateInfo;
    private boolean hasShowFollowAnim;
    private boolean ignoreLongTerm;
    private boolean isBackupFeed;
    private boolean isBlinking;
    private boolean isDeepEnjoy;
    private boolean isFinishPostSoon;
    private boolean isHasShowGuideHot;
    private boolean isHistoryFeed;
    private final boolean isInitLiked;
    private boolean isLastExposeCacheFeed;
    private boolean isNeedShowMulIconRecommendLayout;
    private boolean isOriginFeed;
    private boolean isPreview;
    private boolean isProfileAdFeed;
    private boolean isRecentPost;
    private boolean isRedDotPreloadFeed;
    private int isShowGuideTips;
    private boolean isUnReadBackupFeed;
    private boolean isUnReadCacheFeed;
    private g likeBuffer;
    private boolean markRead;
    private int moreActionPanelActionType;
    private int msgEventFriendLikeCount;
    private int msgEventIncCount;
    private List<? extends FinderCommentInfo> msgEventLikeList;
    private final bb2 musicInfo;
    private boolean nativeDramaStartUnlockCountDownFinish;
    private boolean nativeDramaUnlockCountDownFinish;
    private boolean needShowAnchor;
    private boolean needShowAnchorTips;
    private boolean needToPreload;
    private rg2 poiFocusInfo;
    private int positionType;
    private String productExtra;
    private boolean progressAnchorShown;
    private boolean promotionMute;
    private int readType;
    private Size resizedWidthHeight;
    private boolean showCommentEdu;
    private boolean showLikeTips;
    private boolean showMemberScroll;
    private boolean showShareSns;
    private io2 streamDivider;
    private final JSONObject udfKv;

    public BaseFinderFeed(FinderItem feedObject) {
        bd2 feedBgmInfo;
        o.g(feedObject, "feedObject");
        this.feedObject = feedObject;
        this.isNeedShowMulIconRecommendLayout = true;
        this.msgEventFriendLikeCount = feedObject.getFriendLikeCount();
        this.msgEventIncCount = this.feedObject.getFeedObject().getIncFriendLikeCount();
        LinkedList<FinderCommentInfo> likeList = this.feedObject.getLikeList();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = likeList.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (((FinderCommentInfo) next).getUnreadFlag() == 1) {
                arrayList.add(next);
            }
        }
        this.msgEventLikeList = arrayList;
        this.likeBuffer = this.feedObject.getFeedObject().getLikeBuffer();
        this.isPreview = this.feedObject.getIsPreview();
        FinderObjectDesc objectDesc = this.feedObject.getFeedObject().getObjectDesc();
        this.musicInfo = (objectDesc == null || (feedBgmInfo = objectDesc.getFeedBgmInfo()) == null) ? null : (bb2) feedBgmInfo.getCustom(0);
        this.feedTipsStatus = new o6(null, 1, null);
        this.isInitLiked = s0();
        this.needToPreload = true;
        this.udfKv = new JSONObject();
        this.autoShowProductId = -1L;
        this.productExtra = "";
        this.showMemberScroll = true;
        this.currentCarouselItemType = c.f355275d;
        this.contextInStream = new d(0, 0, false, new e(false, false, 0, new f(0L, 0)), new e(false, false, 0, new f(0L, 0)), new e(false, false, 0, new f(0L, 0)));
    }

    /* renamed from: A, reason: from getter */
    public final boolean getForceMemberPreviewMode() {
        return this.forceMemberPreviewMode;
    }

    public final boolean A0() {
        return (this.feedObject.getMediaType() == 4 || this.feedObject.getMediaType() == 2) && kc.c() - (((long) this.feedObject.getCreateTime()) * 1000) <= 86400000;
    }

    public final void A1(Size size) {
        this.resizedWidthHeight = size;
    }

    public final String B(Context context) throws Resources.NotFoundException {
        String string;
        o.g(context, "context");
        String string2 = context.getResources().getString(R.string.f1f);
        o.f(string2, "getString(...)");
        s1 s1Var = this.contact;
        if (s1Var == null) {
            return string2;
        }
        au0 au0Var = s1Var.field_extInfo;
        if (au0Var != null && au0Var.getInteger(3) == 1) {
            string = context.getResources().getString(R.string.f1h);
            o.f(string, "getString(...)");
        } else {
            au0 au0Var2 = s1Var.field_extInfo;
            if (!(au0Var2 != null && au0Var2.getInteger(3) == 2)) {
                return string2;
            }
            string = context.getResources().getString(R.string.f1g);
            o.f(string, "getString(...)");
        }
        return string;
    }

    /* renamed from: B0, reason: from getter */
    public final boolean getIsRedDotPreloadFeed() {
        return this.isRedDotPreloadFeed;
    }

    public final void B1(boolean z16) {
        this.showCommentEdu = z16;
    }

    /* renamed from: C, reason: from getter */
    public final boolean getHasBlink() {
        return this.hasBlink;
    }

    public final boolean C0() {
        return this.feedObject.isSelfFeed();
    }

    public final void C1(int i16) {
        this.isShowGuideTips = i16;
    }

    /* renamed from: D, reason: from getter */
    public final boolean getHasExposed() {
        return this.hasExposed;
    }

    public final boolean D0() {
        return this.feedObject.isSelfMasterFeed();
    }

    public final void D1(boolean z16) {
        this.showLikeTips = z16;
    }

    /* renamed from: E, reason: from getter */
    public final boolean getHasSeekToAnchor() {
        return this.hasSeekToAnchor;
    }

    /* renamed from: E0, reason: from getter */
    public final int getIsShowGuideTips() {
        return this.isShowGuideTips;
    }

    public final void E1(boolean z16) {
        this.showMemberScroll = z16;
    }

    /* renamed from: F, reason: from getter */
    public final boolean getHasShowAccountUpdateInfo() {
        return this.hasShowAccountUpdateInfo;
    }

    public final void F1(boolean z16) {
        this.showShareSns = z16;
    }

    /* renamed from: G, reason: from getter */
    public final boolean getHasShowFollowAnim() {
        return this.hasShowFollowAnim;
    }

    /* renamed from: G0, reason: from getter */
    public final boolean getIsUnReadBackupFeed() {
        return this.isUnReadBackupFeed;
    }

    public final void G1(io2 io2Var) {
        this.streamDivider = io2Var;
    }

    /* renamed from: H, reason: from getter */
    public final boolean getIgnoreLongTerm() {
        return this.ignoreLongTerm;
    }

    /* renamed from: H0, reason: from getter */
    public final boolean getIsUnReadCacheFeed() {
        return this.isUnReadCacheFeed;
    }

    public final void H1(boolean z16) {
        this.isUnReadBackupFeed = z16;
    }

    /* renamed from: I, reason: from getter */
    public final g getLikeBuffer() {
        return this.likeBuffer;
    }

    public void I0() {
        this.showLikeTips = false;
        this.showShareSns = false;
        J0();
    }

    public final void I1(boolean z16) {
        this.isUnReadCacheFeed = z16;
    }

    /* renamed from: J, reason: from getter */
    public final boolean getMarkRead() {
        return this.markRead;
    }

    public final void J0() {
        this.contextInStream = new d(0, 0, false, new e(false, false, 0, new f(0L, 0)), new e(false, false, 0, new f(0L, 0)), new e(false, false, 0, new f(0L, 0)));
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x001e  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0033  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final org.json.JSONObject J1() throws org.json.JSONException {
        /*
            r5 = this;
            org.json.JSONObject r0 = r5.udfKv
            org.json.JSONObject r0 = ys4.c.a(r0)
            boolean r1 = r5.markRead
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L1e
            wq4.rg2 r1 = r5.poiFocusInfo
            if (r1 == 0) goto L12
            r4 = r2
            goto L13
        L12:
            r4 = r3
        L13:
            if (r4 == 0) goto L1e
            if (r1 == 0) goto L1e
            r4 = 3
            java.lang.String r1 = r1.getString(r4)
            if (r1 != 0) goto L20
        L1e:
            java.lang.String r1 = ""
        L20:
            java.lang.String r4 = "poiid"
            r0.put(r4, r1)
            boolean r1 = r5.markRead
            if (r1 == 0) goto L33
            wq4.rg2 r1 = r5.poiFocusInfo
            if (r1 != 0) goto L2f
            r1 = r2
            goto L30
        L2f:
            r1 = r3
        L30:
            if (r1 == 0) goto L33
            goto L34
        L33:
            r2 = r3
        L34:
            java.lang.String r1 = "if_watching"
            r0.put(r1, r2)
            com.tencent.mm.plugin.finder.storage.FinderItem r1 = r5.feedObject
            int r1 = r1.getProfileTabIndex()
            java.lang.String r2 = "index"
            r0.put(r2, r1)
            b32.s1 r1 = r5.contact
            if (r1 == 0) goto L50
            com.tencent.mm.protocal.protobuf.FinderAuthInfo r1 = r1.field_authInfo
            if (r1 == 0) goto L50
            int r3 = r1.getAuthIconType()
        L50:
            java.lang.String r1 = "auth_type"
            r0.put(r1, r3)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.model.BaseFinderFeed.J1():org.json.JSONObject");
    }

    /* renamed from: K, reason: from getter */
    public final int getMoreActionPanelActionType() {
        return this.moreActionPanelActionType;
    }

    public final void K0(b bVar) {
        this.adCardState = bVar;
    }

    /* renamed from: L, reason: from getter */
    public final int getMsgEventFriendLikeCount() {
        return this.msgEventFriendLikeCount;
    }

    public final void L0(long j16) {
        this.autoShowProductId = j16;
    }

    /* renamed from: M, reason: from getter */
    public final int getMsgEventIncCount() {
        return this.msgEventIncCount;
    }

    public final void M0(boolean z16) {
        this.isBackupFeed = z16;
    }

    public final void N0(boolean z16) {
        this.blink = z16;
    }

    /* renamed from: O, reason: from getter */
    public final List getMsgEventLikeList() {
        return this.msgEventLikeList;
    }

    public final void O0(boolean z16) {
        this.isBlinking = z16;
    }

    /* renamed from: P, reason: from getter */
    public final bb2 getMusicInfo() {
        return this.musicInfo;
    }

    public final void P0(s1 s1Var) {
        this.contact = s1Var;
    }

    /* renamed from: Q, reason: from getter */
    public final boolean getNativeDramaStartUnlockCountDownFinish() {
        return this.nativeDramaStartUnlockCountDownFinish;
    }

    public final void Q0(c cVar) {
        o.g(cVar, "<set-?>");
        this.currentCarouselItemType = cVar;
    }

    /* renamed from: R, reason: from getter */
    public final boolean getNativeDramaUnlockCountDownFinish() {
        return this.nativeDramaUnlockCountDownFinish;
    }

    public final void R0(int i16) {
        this.currentFocusPos = i16;
    }

    /* renamed from: S, reason: from getter */
    public final boolean getNeedShowAnchor() {
        return this.needShowAnchor;
    }

    public final void S0(boolean z16) {
        this.currentUsed = z16;
    }

    /* renamed from: T, reason: from getter */
    public final boolean getNeedShowAnchorTips() {
        return this.needShowAnchorTips;
    }

    public final void T0(boolean z16) {
        this.isDeepEnjoy = z16;
    }

    /* renamed from: U, reason: from getter */
    public final boolean getNeedToPreload() {
        return this.needToPreload;
    }

    public final void U0(int i16) {
        this.enhanceFromEventType = i16;
    }

    /* renamed from: V, reason: from getter */
    public final rg2 getPoiFocusInfo() {
        return this.poiFocusInfo;
    }

    public final void V0(long j16) {
        this.enhanceFromFeedId = j16;
    }

    /* renamed from: W, reason: from getter */
    public final int getPositionType() {
        return this.positionType;
    }

    public final void W0(FinderItem finderItem) {
        o.g(finderItem, "<set-?>");
        this.feedObject = finderItem;
    }

    /* renamed from: X, reason: from getter */
    public final String getProductExtra() {
        return this.productExtra;
    }

    public final void X0(boolean z16) {
        this.isFinishPostSoon = z16;
    }

    /* renamed from: Y, reason: from getter */
    public final boolean getProgressAnchorShown() {
        return this.progressAnchorShown;
    }

    public final void Y0(boolean z16) {
        this.forceMemberPreviewMode = z16;
    }

    /* renamed from: Z, reason: from getter */
    public final boolean getPromotionMute() {
        return this.promotionMute;
    }

    public final void Z0(boolean z16) {
        this.hasBlink = z16;
    }

    /* renamed from: a0, reason: from getter */
    public final int getReadType() {
        return this.readType;
    }

    public final void a1(boolean z16) {
        this.hasExposed = z16;
        if (z16) {
            this.isUnReadCacheFeed = false;
            m2.j("BaseFinderFeed", this + " exposed!", null);
        }
    }

    /* renamed from: b0, reason: from getter */
    public final Size getResizedWidthHeight() {
        return this.resizedWidthHeight;
    }

    public final void b1(boolean z16) {
        this.hasSeekToAnchor = z16;
    }

    public String c0() {
        String sessionBuffer = this.feedObject.getFeedObject().getSessionBuffer();
        return sessionBuffer == null ? "" : sessionBuffer;
    }

    public final void c1(boolean z16) {
        this.hasShowAccountUpdateInfo = z16;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.r0
    public int d(r0 obj) {
        o.g(obj, "obj");
        BaseFinderFeed baseFinderFeed = obj instanceof BaseFinderFeed ? (BaseFinderFeed) obj : null;
        if (baseFinderFeed != null) {
            FinderItem finderItem = baseFinderFeed.feedObject;
            long j16 = finderItem.field_id;
            if (j16 != 0) {
                long j17 = this.feedObject.field_id;
                if (j17 != 0 && j16 == j17) {
                    return 0;
                }
            }
            if (finderItem.getLocalId() > 0 && this.feedObject.getLocalId() > 0 && baseFinderFeed.feedObject.getLocalId() == this.feedObject.getLocalId()) {
                return 0;
            }
            if (this.feedObject.getCreateTime() > baseFinderFeed.feedObject.getCreateTime()) {
                return 1;
            }
        }
        return -1;
    }

    /* renamed from: d0, reason: from getter */
    public final boolean getShowCommentEdu() {
        return this.showCommentEdu;
    }

    public final void d1(boolean z16) {
        this.hasShowFollowAnim = z16;
    }

    public final boolean e() {
        return this.feedObject.isPostFinish() || this.feedObject.getPostInfo().getInteger(4) >= 100 || this.feedObject.isPostFakeOk();
    }

    /* renamed from: e0, reason: from getter */
    public final boolean getShowLikeTips() {
        return this.showLikeTips;
    }

    public final void e1(boolean z16) {
        this.isHasShowGuideHot = z16;
    }

    public boolean equals(Object obj) {
        return obj instanceof BaseFinderFeed ? getItemId() == ((BaseFinderFeed) obj).getItemId() : super.equals(obj);
    }

    /* renamed from: f0, reason: from getter */
    public final boolean getShowMemberScroll() {
        return this.showMemberScroll;
    }

    public final void f1(boolean z16) {
        this.isHistoryFeed = z16;
    }

    /* renamed from: g0, reason: from getter */
    public final boolean getShowShareSns() {
        return this.showShareSns;
    }

    public final void g1(boolean z16) {
        this.ignoreLongTerm = z16;
    }

    @Override // c75.c
    public long getItemId() {
        FinderItem finderItem = this.feedObject;
        long j16 = finderItem.field_id;
        return j16 == 0 ? finderItem.getLocalId() : j16;
    }

    @Override // c75.c
    public int h() {
        return this.feedObject.getMediaType();
    }

    /* renamed from: h0, reason: from getter */
    public final io2 getStreamDivider() {
        return this.streamDivider;
    }

    public final void h1(boolean z16) {
        this.isLastExposeCacheFeed = z16;
    }

    public int hashCode() {
        return (int) getItemId();
    }

    /* renamed from: i0, reason: from getter */
    public final JSONObject getUdfKv() {
        return this.udfKv;
    }

    public final void i1(boolean z16) {
        this.markRead = z16;
    }

    public final boolean j(Context context) {
        o.g(context, "context");
        if (!this.feedObject.isProfileShowFromSns()) {
            return false;
        }
        z zVar = z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        int integer = ((jz) ((k9) zVar.a((AppCompatActivity) context).c(k9.class))).J3().getInteger(5);
        return integer == 1 || integer == 8;
    }

    /* renamed from: j0, reason: from getter */
    public final boolean getIsBackupFeed() {
        return this.isBackupFeed;
    }

    public final void j1(int i16) {
        this.moreActionPanelActionType = i16;
    }

    /* renamed from: k, reason: from getter */
    public final b getAdCardState() {
        return this.adCardState;
    }

    /* renamed from: k0, reason: from getter */
    public final boolean getIsBlinking() {
        return this.isBlinking;
    }

    public final void k1(boolean z16) {
        this.nativeDramaStartUnlockCountDownFinish = z16;
    }

    /* renamed from: l0, reason: from getter */
    public final boolean getIsDeepEnjoy() {
        return this.isDeepEnjoy;
    }

    public final void l1(boolean z16) {
        this.nativeDramaUnlockCountDownFinish = z16;
    }

    /* renamed from: m, reason: from getter */
    public final long getAutoShowProductId() {
        return this.autoShowProductId;
    }

    /* renamed from: m0, reason: from getter */
    public final boolean getIsFinishPostSoon() {
        return this.isFinishPostSoon;
    }

    public final void m1(boolean z16) {
        this.needShowAnchor = z16;
    }

    public final String n() {
        String string;
        s1 s1Var = this.contact;
        String avatarUrl = s1Var != null ? s1Var.getAvatarUrl() : null;
        if (avatarUrl == null || avatarUrl.length() == 0) {
            FinderContact contact = this.feedObject.getFeedObject().getContact();
            avatarUrl = contact != null ? contact.getHeadUrl() : null;
        }
        if (!i0.B(this.feedObject.getFeedObject())) {
            return avatarUrl;
        }
        f5 f5Var = (f5) n0.c(f5.class);
        FinderObject feedObject = this.feedObject.getFeedObject();
        ((w6) f5Var).getClass();
        f1 f1VarB = b0.b(feedObject);
        return (f1VarB == null || (string = f1VarB.getString(1)) == null) ? avatarUrl : string;
    }

    /* renamed from: n0, reason: from getter */
    public final boolean getIsHasShowGuideHot() {
        return this.isHasShowGuideHot;
    }

    public final void n1(boolean z16) {
        this.needShowAnchorTips = z16;
    }

    /* renamed from: o, reason: from getter */
    public final boolean getBlink() {
        return this.blink;
    }

    /* renamed from: o0, reason: from getter */
    public final boolean getIsHistoryFeed() {
        return this.isHistoryFeed;
    }

    public final void o1(boolean z16) {
        this.isNeedShowMulIconRecommendLayout = z16;
    }

    public final String p() {
        return this.feedObject.getClientId();
    }

    /* renamed from: p0, reason: from getter */
    public final boolean getIsInitLiked() {
        return this.isInitLiked;
    }

    public final void p1(boolean z16) {
        this.needToPreload = z16;
    }

    /* renamed from: q, reason: from getter */
    public final s1 getContact() {
        return this.contact;
    }

    public final void q1(boolean z16) {
        this.isOriginFeed = z16;
    }

    /* renamed from: r, reason: from getter */
    public final d getContextInStream() {
        return this.contextInStream;
    }

    /* renamed from: r0, reason: from getter */
    public final boolean getIsLastExposeCacheFeed() {
        return this.isLastExposeCacheFeed;
    }

    public final void r1(rg2 rg2Var) {
        this.poiFocusInfo = rg2Var;
    }

    /* renamed from: s, reason: from getter */
    public final c getCurrentCarouselItemType() {
        return this.currentCarouselItemType;
    }

    public final boolean s0() {
        return this.feedObject.getFeedObject().getLikeFlag() == 1;
    }

    public final void s1(int i16) {
        this.positionType = i16;
    }

    /* renamed from: t, reason: from getter */
    public final int getCurrentFocusPos() {
        return this.currentFocusPos;
    }

    /* renamed from: t0, reason: from getter */
    public final boolean getIsNeedShowMulIconRecommendLayout() {
        return this.isNeedShowMulIconRecommendLayout;
    }

    public final void t1(String str) {
        o.g(str, "<set-?>");
        this.productExtra = str;
    }

    public String toString() {
        Integer numValueOf = Integer.valueOf(this.feedObject.getCreateTime());
        if (this.feedObject.getMediaList().size() > 0) {
            this.feedObject.getMediaList().get(0).getString(0);
        }
        return "id=[" + this.feedObject.field_id + ',' + v.t(this.feedObject.field_id) + "] type=" + this.feedObject.getMediaType() + " localId=" + this.feedObject.getLocalId() + " time:" + numValueOf + " ";
    }

    /* renamed from: u, reason: from getter */
    public final boolean getCurrentUsed() {
        return this.currentUsed;
    }

    /* renamed from: u0, reason: from getter */
    public final boolean getIsOriginFeed() {
        return this.isOriginFeed;
    }

    public final void u1(boolean z16) {
        this.isProfileAdFeed = z16;
    }

    public final boolean v0() {
        return this.feedObject.isPostFailed();
    }

    public final void v1(boolean z16) {
        this.progressAnchorShown = z16;
    }

    /* renamed from: w, reason: from getter */
    public final int getEnhanceFromEventType() {
        return this.enhanceFromEventType;
    }

    public final boolean w0() {
        return this.feedObject.isPostFakeOk();
    }

    public final void w1(boolean z16) {
        this.promotionMute = z16;
    }

    /* renamed from: x, reason: from getter */
    public final long getEnhanceFromFeedId() {
        return this.enhanceFromFeedId;
    }

    /* renamed from: x0, reason: from getter */
    public final boolean getIsPreview() {
        return this.isPreview;
    }

    public final void x1(int i16) {
        this.readType = i16;
    }

    /* renamed from: y, reason: from getter */
    public final FinderItem getFeedObject() {
        return this.feedObject;
    }

    /* renamed from: y0, reason: from getter */
    public final boolean getIsProfileAdFeed() {
        return this.isProfileAdFeed;
    }

    public final void y1(boolean z16) {
        this.isRecentPost = z16;
    }

    /* renamed from: z, reason: from getter */
    public final o6 getFeedTipsStatus() {
        return this.feedTipsStatus;
    }

    /* renamed from: z0, reason: from getter */
    public final boolean getIsRecentPost() {
        return this.isRecentPost;
    }

    public final void z1(boolean z16) {
        this.isRedDotPreloadFeed = z16;
    }
}
